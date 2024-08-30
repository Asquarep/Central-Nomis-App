package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.FileDetail;
import org.nomis.central.domain.entity.SyncQueue;
import org.nomis.central.domain.entity.SyncQueueTracker;
import org.nomis.central.domain.entity.User;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.nomis.central.repository.SyncQueueRepository;
import org.nomis.central.repository.SyncQueueTrackerRepository;
import org.nomis.central.service.SyncService;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class SyncServiceImpl  implements SyncService {
    public static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyyMMddHHmmss");
    public static final String UPLOADED = "Uploaded";
    public static final int UN_ARCHIVED = 0;
    private final UserServiceImpl userServiceImpl;
    private String API_URL = "/api/v1/sync-file/receive-data";


    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final SyncQueueRepository syncQueueRepository;

    private final SyncQueueTrackerRepository syncQueueTrackerRepository;

    public ResponseEntity<Set<String>> ingestJson(MultipartFile file, String cboProjectId, FileDetail fileDetail) throws IOException {
        User user =  userServiceImpl.getCurrentLoggedInUser();
        log.info("user {}", user.getUserName());

        String jsonFileName = file.getOriginalFilename();
        log.info("json name {}",jsonFileName);

        SyncQueue syncQueue;

        Optional<SyncQueue> optionalSyncQueue = syncQueueRepository.findTopByGenKey(fileDetail.getGenKey());

        log.info("Optional Sync queue {}", optionalSyncQueue);
        //check if there is previous sync instance
        if(optionalSyncQueue.isPresent()){
            syncQueue = optionalSyncQueue.get();
        }else {
            syncQueue = new SyncQueue();
            syncQueue.setHistoryUuid(UUID.fromString(fileDetail.getHistory()));
            syncQueue.setGenKey(fileDetail.getGenKey());
        }
        //Queue setting & saving...
        syncQueue.setFileName(jsonFileName);
        syncQueue.setDateCreated(LocalDateTime.now());
        syncQueue.setTableName(jsonFileName);
        syncQueue.setCboProjectId(cboProjectId);
        syncQueue.setCreatedBy(user.getUserName());
        syncQueue.setReceivedSize((int)file.getSize());
        syncQueue = syncQueueRepository.save(syncQueue);

        log.info("successfully saved  file to sync queue: {}", syncQueue);

        //Check if tracker exist ...
        SyncQueueTracker tracker = new SyncQueueTracker();
        Optional<SyncQueueTracker> optionalSyncQueueTracker = syncQueueTrackerRepository
                .checkSyncQueueTrackerFile(jsonFileName, cboProjectId);

        //Check & get the details
        if(optionalSyncQueueTracker.isPresent()){
            tracker = optionalSyncQueueTracker.get();
            log.info("{} Already exist...", jsonFileName);
        }

        //Queue tracker set & saving...
        tracker.setTimeCreated(LocalDateTime.now());
        tracker.setQueueUuid(syncQueue.getUuid());
        tracker.setCboProjectId(cboProjectId);
        tracker.setHistoryUuid(UUID.fromString(fileDetail.getHistory()));
        tracker.setCreatedBy(user.getUserName());
        tracker.setFileName(jsonFileName);
        tracker.setStatus(UPLOADED);
        tracker.setArchived(UN_ARCHIVED);

        syncQueueTrackerRepository.save(tracker);
        log.info("Saved to file to log queue");

        return ResponseEntity.ok(syncQueueTrackerRepository
                .findAllByCboProjectIdAndQueueUuidOrderByIdDesc(syncQueue
                        .getCboProjectId(), syncQueue.getUuid())
                .stream()
                .map(SyncQueueTracker::getFileName)
                .collect(Collectors.toSet()));
    }
}
