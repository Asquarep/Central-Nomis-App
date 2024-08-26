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
    public static final String KEY_SERVER = "key-server";
    public static final String FILE_SERVER = "file-server";
    public static final int HOURS_24 = 24;
    public static final int MINUTES_IN_DAY = 1439;
    private final UserServiceImpl userServiceImpl;
    private String API_URL = "/api/v1/sync-file/receive-data";


    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

//    private final UserDetails userDetails;
    private final SyncQueueRepository syncQueueRepository;

    private final SyncQueueTrackerRepository syncQueueTrackerRepository;

    private final OrganisationUnitRepository orgUnitRepository;

    public static final String VERSION = "version";
    public static final String GEN_KEY = "genKey";

    private final static LocalDateTime WAY_BACK_IN_TIME  = LocalDateTime.of(1985, 1, 1, 1, 1, 1);





    public ResponseEntity<Set<String>> ingestJson(MultipartFile file, String cboProjectId, FileDetail fileDetail) throws IOException {
        User user =  userServiceImpl.getCurrentLoggedInUser();
        log.info("user {}", user.getUserName());

        String jsonFileName = file.getOriginalFilename();
        log.info("json name {}",jsonFileName);

        SyncQueue syncQueue;
       // byte[] data = file.getBytes();

        //forwarding..
//        ResponseEntity<String> response = sendingToFileServer(data, file.getOriginalFilename(), uid, fileDetail);
//        //check if successful...
//        if(!response.getStatusCode().is2xxSuccessful()) {
//            //return ResponseEntity.status(response.getStatusCode()).body("Error sending file: " + response.getBody());
//            throw new RuntimeException(response.getBody());
//        }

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



//    /**
//     * sending file to File Server
//     * @Param data
//     * @Param folder
//     * @Param datimId
//     * @Param version
//     * @Param fileDetail
//     * @return boolean
//     */
//    @Override
//    public ResponseEntity<String> sendingToFileServer(byte[] data, String folder, String datimId, FileDetail fileDetail) throws IOException {
//        Long facilityId = this.getFacilityId(datimId);
//        Optional<SyncQueueTracker> optionalSyncQueueTracker = syncQueueTrackerRepository
//                .findTopByFileNameAndFacilityId(fileDetail.getFileName(), facilityId);
//
//        ResponseEntity<String> responseEntity = pushToServer(data, datimId, fileDetail);
//        if (responseEntity.getStatusCode() != HttpStatus.OK) {
//            log.info("responseEntity not successful {}", responseEntity.getBody());
//            return ResponseEntity.status(responseEntity.getStatusCode()).body("Error sending data: " + responseEntity.getBody());
//        }
//        log.info("responseEntity successful {}", responseEntity.getBody());
//        //write data to file
//        User user =  userDetails.getUserDetails();
//
//        Optional <SyncQueue> optionalSyncQueue = syncQueueRepository.findTopByGenKey(fileDetail.getGenKey());
//        List<SyncQueueTracker> queueTrackers = syncQueueTrackerRepository.findAllByHistoryUuidOrderByIdDesc(UUID.fromString(fileDetail.getHistory()));
//        SyncQueue syncQueue = new SyncQueue();
//        SyncQueueTracker tracker = new SyncQueueTracker();
//        LocalDateTime now = LocalDateTime.now();
//
//        if(optionalSyncQueue.isPresent()){
//            syncQueue = optionalSyncQueue.get();
//            log.info("sync queue is found", syncQueue.getId());
//        } else {
//            syncQueue.setProcessed(UN_ARCHIVED);
//            syncQueue.setFileName(fileDetail.getFileName());
//            syncQueue.setDateCreated(now);
//            syncQueue.setDateModified(now);
//            syncQueue.setTableName(fileDetail.getFileName());
//            syncQueue.setProcessedSize(0);
//            syncQueue.setCboProjectId(cboProjectId);
//            syncQueue.setCreatedBy(user.getFirstName().concat(" ").concat(user.getLastName()));
//            syncQueue.setVersion(fileDetail.getVersion());
//            syncQueue.setHistoryUuid(UUID.fromString(fileDetail.getTracker()));
//            syncQueue.setMessage(responseEntity.getBody());
//            syncQueue.setGenKey(fileDetail.getGenKey());
//        }
//        syncQueue.setReceivedSize(queueTrackers.size() + 1);
//        syncQueue.setDateModified(now);
//        syncQueue = syncQueueRepository.save(syncQueue);
//
//        //check if file tracker already exist
//        if(!optionalSyncQueueTracker.isPresent()) {
//            tracker.setTimeCreated(now);
//            tracker.setHistoryUuid(syncQueue.getHistoryUuid());
//            tracker.setQueueUuid(syncQueue.getUuid());
//            tracker.setFileName(fileDetail.getFileName());
//            tracker.setStatus(UPLOADED);
//            tracker.setArchived(UN_ARCHIVED);
//            tracker.setFacilityId(facilityId);
//            tracker.setCreatedBy(user.getUserName());
//        }else {
//            tracker = optionalSyncQueueTracker.get();
//        }
//        //save the tracker
//        syncQueueTrackerRepository.save(tracker);
//        return responseEntity;
//    }
//
//
//
//    /**
//     * forward appKey for validation
//     * @Param appKey
//     * @Param datimId
//     * @return ResponseEntity<String>
//     */
//    public ResponseEntity<String> forwardAppKeyForValidation(String appKey, String datimId) {
//        SyncServerConfig syncServerConfig = syncServerConfigRepository
//                .findByServerName(KEY_SERVER)
//                .orElseThrow(()-> new EntityNotFoundException(SyncServerConfig.class, "Config", "not found"));
//
//        HttpHeaders headers = new HttpHeaders();
//        ResponseEntity<String> responseEntity = null;
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        log.info("appKey  - {}", appKey);
//
//        HttpEntity<String> entity = new HttpEntity<>(appKey, headers);
//
//
//        String apiUrl = syncServerConfig.getUrl() + "/api/v1/facility-key/app-key/facility";
//        log.info("apiUrl {}", apiUrl);
//        RestTemplate restTemplate = new RestTemplate();
//
//        try {
//            responseEntity = restTemplate.exchange(apiUrl, HttpMethod.POST, entity, String.class);
//            //if no error
//            if (responseEntity.getStatusCode() == HttpStatus.OK && responseEntity.getBody().equals(datimId)) {
//                log.info("responseEntity body: ", responseEntity.getBody());
//                log.info("responseEntity code: ", responseEntity.getStatusCode());
//                log.info("responseEntity successful {}", responseEntity.getBody());
//                return responseEntity;
//            }else {
//                log.info("responseEntity not successful {}", responseEntity.getBody());
//                return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body("Error validating key, check key concurrence " + responseEntity.getBody());
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
//        }
//    }
//


}
