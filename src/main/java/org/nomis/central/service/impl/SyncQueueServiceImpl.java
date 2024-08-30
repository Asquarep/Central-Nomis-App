package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.FileDetail;
import org.nomis.central.domain.dto.SyncQueueDto;
import org.nomis.central.domain.dto.SyncQueueTrackerDto;
import org.nomis.central.domain.entity.CboProject;
import org.nomis.central.domain.entity.SyncQueue;
import org.nomis.central.domain.entity.SyncQueueTracker;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.SyncQueueRepository;
import org.nomis.central.repository.SyncQueueTrackerRepository;

import org.nomis.central.service.SyncQueueService;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class SyncQueueServiceImpl implements SyncQueueService {

    private final SyncQueueRepository syncQueueRepository;
    private final SyncQueueTrackerRepository syncQueueTrackerRepository;
    private final List<SyncQueueTrackerDto> queueTrackerDtos = new ArrayList<>();
    private static final LocalDateTime WAY_BACK_IN_TIME = LocalDateTime.of(1985, 1, 1, 1, 1, 1);
    private final CboProjectServiceImpl cboProjectService;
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




    public ResponseEntity<Set<String>> upload(
            String genKey, String appKey, String version,
            String configVersion, String historyUuid,
            MultipartFile file, String cboProjectId) throws IOException {

        log.info("entering the upload method in the serviceImpl....");

        if (file == null) {
            return getNumberOfFilesSynced(genKey);
        }

        // Check for sync version
//        checkSyncVersion(version);

        // Check config version
//        checkConfigVersion(configVersion);

        // Get CboProject by UID
        CboProject cboProjectByUid = cboProjectService.getCboProjectByUid(cboProjectId);
        String cboProjectUid = cboProjectByUid.getUid();

        // Check app key validity
//        ResponseEntity<String> keyServerMgtAppKey = syncService.forwardAppKeyForValidation(appKey, cboProjectUid);
//
//        if (keyServerMgtAppKey.getStatusCode() != HttpStatus.OK) {
//            Set<String> error = new HashSet<>();
//            error.add(keyServerMgtAppKey.getBody());
//            return ResponseEntity.status(keyServerMgtAppKey.getStatusCode()).body(error);
//        }
//
//        if (version.isEmpty()) {
//            throw new EntityNotFoundException("Version required for syncing a file");
//        }

        // Process the file
        String name = file.getOriginalFilename();
        log.info("filename: {}",name);

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        log.info("Filename: {}", name);

        FileDetail fileDetail = new FileDetail(historyUuid, historyUuid, name, version, genKey, appKey, cboProjectUid);
        return syncService.ingestJson(file, cboProjectUid, fileDetail);
    }


    private void checkConfigVersion(String configVersion) {
        if (configVersion != null && convertConfigVersionToInteger(configVersion)
                < convertConfigVersionToInteger(CONFIG_VERSION)) {
            throw new EntityNotFoundException("Config version not valid. Must be version " + CONFIG_VERSION + " and above.");
        }
    }


    private void checkSyncVersion(String version) {
        if (version == null || version.split("\\.").
                length > 3 || convertSyncVersionToInteger(version) < convertSyncVersionToInteger(VERSION)) {
            throw new EntityNotFoundException("Version not valid | must be equal to or greater than " + VERSION);
        }
    }




    private Integer convertSyncVersionToInteger(String version) {
        // split the version number by '.' and join the array, and get the first three values, and convert to integer
        return Integer.parseInt(String.join("", version.split("\\.")).substring(0, 3));
    }


    private Integer convertConfigVersionToInteger(String version) {
        // split the version number by '.' and join the array, and get the first two values, and convert to integer
        return Integer.parseInt(String.join("", version.split("\\.")).substring(0, 2));
    }


    /**
     * get Number Of Files Synced
     *
     * @return ResponseEntity<String>
     * @Param genKey
     */
    @Override
    public ResponseEntity<Set<String>> getNumberOfFilesSynced(String genKey) {
        Optional<SyncQueue> optionalSyncQueue = syncQueueRepository.findTopByGenKey(genKey);
        SyncQueue syncQueue;
        Set<String> name = new HashSet<>();

        if (optionalSyncQueue.isPresent()) {
            syncQueue = optionalSyncQueue.get();
        }
        else {
            return ResponseEntity.ok(name);
        }
        return ResponseEntity
                .ok(syncQueueTrackerRepository
                        .findAllByCboProjectIdAndQueueUuidOrderByIdDesc(syncQueue
                                .getCboProjectId(), syncQueue.getUuid())
                        .stream()
                        .map(SyncQueueTracker::getFileName)
                        .collect(Collectors.toSet()));
    }



}


