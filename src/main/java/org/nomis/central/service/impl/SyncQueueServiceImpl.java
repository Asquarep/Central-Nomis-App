package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.FileDetail;
import org.nomis.central.domain.dto.SyncPerFacility;
import org.nomis.central.domain.dto.SyncQueueDto;
import org.nomis.central.domain.dto.SyncQueueTrackerDto;
import org.nomis.central.domain.entity.CboProject;
import org.nomis.central.domain.entity.SyncQueue;
import org.nomis.central.domain.entity.SyncQueueTracker;
import org.nomis.central.domain.entity.User;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.CboProjectRepository;
import org.nomis.central.repository.SyncQueueRepository;
import org.nomis.central.repository.SyncQueueTrackerRepository;

import org.nomis.central.service.SyncPerIp;
import org.nomis.central.service.SyncQueueService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static org.nomis.central.service.impl.SyncServiceImpl.MINUTES_IN_DAY;
import static org.nomis.central.service.impl.SyncServiceImpl.UN_ARCHIVED;

@Service
@Slf4j
@RequiredArgsConstructor
public class SyncQueueServiceImpl implements SyncQueueService {

    private final SyncQueueRepository syncQueueRepository;
    private final SyncQueueTrackerRepository syncQueueTrackerRepository;
    private final List<SyncQueueTrackerDto> queueTrackerDtos = new ArrayList<>();
    private static final LocalDateTime WAY_BACK_IN_TIME = LocalDateTime.of(1985, 1, 1, 1, 1, 1);
    private final CboProjectServiceImpl cboProjectService;
    private final UserServiceImpl userServiceImpl;
    private final CboProjectRepository cboProjectRepository;
    public static final String VERSION = "2.2.2";
    public static final String CONFIG_VERSION = "1.9";

    private final SyncServiceImpl syncService;



    /**
     * get All SyncQueue By SyncQueue Id
     *
     * @param syncQueueId
     * @return SyncQueueDto
     */
    @Override
    public SyncQueueDto getAllSyncQueueById(Long syncQueueId) {

        SyncQueueDto syncQueueDto = new SyncQueueDto();
        SyncQueue syncQueue = syncQueueRepository.findTopByIdOrderByIdDesc(syncQueueId)
                .orElseThrow(() -> new EntityNotFoundException("SyncQueue not found for ID: " + syncQueueId));

        BeanUtils.copyProperties(syncQueue, syncQueueDto);
        return syncQueueDto;
    }


    /**
     * get All Sync Queue Tracker By FacilityId
     *
     * @param cboProjectId
     * @param recent
     * @return List<SyncQueueTracker>
     */
    @Override
    public List<SyncQueueTracker> getAllSyncQueueByCboProjectId(String cboProjectId, Boolean recent) {
        List<SyncQueueTracker> trackers = syncQueueTrackerRepository.findAllByCboProjectIdOrderByIdDesc(cboProjectId);
        if (trackers.isEmpty()) {
            throw new EntityNotFoundException("No SyncQueueTrackers found for the specified Cbo project");
        }
        return trackers;
    }


    /**
     * get All Sync Queue By FacilityId
     *
     * @param historyUuid
     * @return List<SyncQueueTrackerDto>
     */
    @Override
    public List<SyncQueueTrackerDto> getAllTrackerForCboProjectAndQueue(UUID historyUuid) {


        try {
            List<SyncQueueTracker> queueTrackers = syncQueueTrackerRepository.findAllByHistoryUuidOrderByIdDesc(historyUuid);
            for (SyncQueueTracker queueTracker : queueTrackers) {
                SyncQueueTrackerDto queueTrackerDto = new SyncQueueTrackerDto();
                BeanUtils.copyProperties(queueTracker, queueTrackerDto);
                queueTrackerDtos.add(queueTrackerDto);
            }
        } catch (Exception e) {
            log.info("error occurred: {}", e.getMessage());
            throw new EntityNotFoundException("Failed to retrieve SyncQueueTrackers for the specified history UUID");
        }
        return queueTrackerDtos;
    }


    /**
     * get All Sync queue tracker By sync queue uuid
     *
     * @param queueUuid
     * @return List<SyncQueueTrackerDto>
     */
    @Override
    public List<SyncQueueTrackerDto> getAllSyncQueueTrackersByQueueId(UUID queueUuid) {
        return queueUuid != null
                ? syncQueueTrackerRepository.findAllByQueueUuid(queueUuid)
                .stream().map(eachTracker -> {
                    SyncQueueTrackerDto syncQueueTrackerDto = new SyncQueueTrackerDto();
                    BeanUtils.copyProperties(eachTracker, syncQueueTrackerDto);
                    return syncQueueTrackerDto;
                })
                .distinct() //remove duplicate
                .collect(Collectors.toList())
                : new ArrayList<>();
    }


    /**
     * getAllTrackerForFacilityBySyncQueueUuid
     *
     * @param syncQueueUuid
     * @return List<SyncQueueTrackerDto>
     */
    @Override
    public List<SyncQueueTrackerDto> getAllTrackerForCboProjectBySyncQueueUuid(UUID syncQueueUuid) {
        if (!queueTrackerDtos.isEmpty()) queueTrackerDtos.clear();
        syncQueueTrackerRepository.findAllByQueueUuidOrderByIdDesc(syncQueueUuid).forEach(queueTracker -> {
            SyncQueueTrackerDto queueTrackerDto = new SyncQueueTrackerDto();
            BeanUtils.copyProperties(queueTracker, queueTrackerDto);
            queueTrackerDtos.add(queueTrackerDto);
        });
        return queueTrackerDtos;
    }


    @Override
    public List<SyncPerIp> getSyncQueuePerIP(){
        LocalDateTime end = LocalDateTime.now();
        LocalDateTime start = WAY_BACK_IN_TIME;

        User user = userServiceImpl.getCurrentLoggedInUser();

        List<String> cboProjectUids = cboProjectRepository.findByUserIdAndArchivedStatus(user.getId(), UN_ARCHIVED)
                .stream().map(CboProject::getUid)
                .collect(Collectors.toList());

        return syncQueueRepository.getSyncQueuePerIpAndDateRange(cboProjectUids, start, end);
    }


    @Override
    public List<SyncPerIp> getSyncQueuePerIPByDateRange(LocalDate start, LocalDate end) {

        LocalDateTime startTime = start.atStartOfDay();
        LocalDateTime endTime = end.atStartOfDay().plusMinutes(MINUTES_IN_DAY);

        User user = userServiceImpl.getCurrentLoggedInUser();
        List<String> cboProjectUids = cboProjectRepository.findByUserIdAndArchivedStatus(user.getId(), UN_ARCHIVED)
                .stream().map(CboProject::getUid)
                .collect(Collectors.toList());

        return syncQueueRepository.getSyncQueuePerIpAndDateRange(cboProjectUids, startTime, endTime);
    }



//    @Override
//    public List<SyncPerFacility> getSyncQueuePerFacility(LocalDate start, LocalDate end) {
//        LocalDateTime startTime = start.atStartOfDay();
//        LocalDateTime endTime = end.atStartOfDay().plusMinutes(MINUTES_IN_DAY);
//        log.info("Start Time: {}, End time: {}", startTime, endTime);
//
//
//        User user = userServiceImpl.getCurrentLoggedInUser();
//        List<String> cboProjectUids = cboProjectRepository.findByUserIdAndArchivedStatus(user.getId(), UN_ARCHIVED)
//                .stream().map(CboProject::getUid)
//                .collect(Collectors.toList());
//
//        return syncQueueRepository.getSyncQueuePerFacilityAndDateRange(cboProjectUids, startTime, endTime);
//    }


}


