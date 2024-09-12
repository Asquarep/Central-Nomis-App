package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.FileDetail;
import org.nomis.central.domain.dto.SyncCatalogue;
import org.nomis.central.domain.entity.*;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.*;
import org.nomis.central.service.SyncService;
import org.springframework.beans.BeanUtils;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static org.nomis.central.utils.ConstantUtility.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class SyncServiceImpl  implements SyncService {

    public static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyyMMddHHmmss");
    public static final String UPLOADED = "Uploaded";
    public static final int UN_ARCHIVED = 0;
    private final UserServiceImpl userServiceImpl;
    private String API_URL = "/api/v1/sync-file/import";

    public static final String FILE_SERVER = "file-server";

    private final CboProjectServiceImpl cboProjectService;

    private final CboProjectRepository cboProjectRepository;
    private final ImplementerRepository implementerRepository;

    private final static String [] processed = {PROCESSED};
    private final static String [] errors = {ERROR_WHILE_PROCESSING};

    private final SyncQueueRepository syncQueueRepository;

    private final SyncQueueTrackerRepository syncQueueTrackerRepository;

    private final OrganisationUnitRepository orgUnitRepository;

    private final  SyncServerConfigRepository syncServerConfigRepository;

    public static final String GEN_KEY = "genKey";
    public static final String VERSION = "2.2.2";
    public static final String CONFIG_VERSION = "1.9";

    private final static LocalDateTime WAY_BACK_IN_TIME  = LocalDateTime.of(1985, 1, 1, 1, 1, 1);
    public static final int MINUTES_IN_DAY = 1439;



    @Override
    public ResponseEntity<Set<String>> upload(
            String genKey, String appKey, String version,
            String configVersion, String historyUuid,
            MultipartFile file, String cboProjectId) throws IOException {

        log.info("entering the upload method in the serviceImpl....");
        log.info("GENKEY.... {}", genKey);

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
        return ingestJson(file, cboProjectUid, fileDetail);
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




    public ResponseEntity<Set<String>> ingestJson(MultipartFile file, String cboProjectId, FileDetail fileDetail) throws IOException {
        User user =  userServiceImpl.getCurrentLoggedInUser();
        log.info("user {}", user.getUserName());

        String jsonFileName = file.getOriginalFilename();
        log.info("json name {}",jsonFileName);

        SyncQueue syncQueue;
        byte[] data = file.getBytes();

        //forwarding..
        ResponseEntity<String> response = sendingToFileServer(data, file.getOriginalFilename(), cboProjectId, fileDetail);
        log.info("response: {}",response);
        //check if successful...
        if(!response.getStatusCode().is2xxSuccessful()) {
            //return ResponseEntity.status(response.getStatusCode()).body("Error sending file: " + response.getBody());
            throw new RuntimeException(response.getBody());
        }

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
        syncQueue.setProcessed(0);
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



    /**
     * sending file to File Server
     * @Param data
     * @Param folder
     * @Param datimId
     * @Param version
     * @Param fileDetail
     * @return boolean
     */
    @Override
    public ResponseEntity<String> sendingToFileServer(byte[] data, String folder, String cboProjectId, FileDetail fileDetail) throws IOException {

        ResponseEntity<String> responseEntity = pushToServer(data, cboProjectId, fileDetail);

        if (responseEntity.getStatusCode() != HttpStatus.OK) {
            log.info("responseEntity not successful {}", responseEntity.getBody());
        }

        log.info("responseEntity successful {}", responseEntity.getBody());

        return ResponseEntity.status(responseEntity.getStatusCode())
                .body("Error sending data: " + responseEntity.getBody());

    }



    private ResponseEntity<String> pushToServer(byte[] data, String cboProjectId, FileDetail fileDetail) {

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_STREAM_JSON);

        headers.set(VERSION, fileDetail.getVersion());
        headers.set(GEN_KEY, fileDetail.getGenKey());
        log.info("gen key is {}", fileDetail.getGenKey());



        HttpEntity<byte[]> request = new HttpEntity<>(data, headers);
        SyncServerConfig syncServerConfig = findByServerName(FILE_SERVER);

        String apiUrl = syncServerConfig.getUrl() + API_URL + "/%s/%s/%s/%s?generationKey=%s";
        apiUrl = String.format(apiUrl, cboProjectId,
                fileDetail.getHistory(), fileDetail.getTracker(),
                fileDetail.getFileName(),
                URLEncoder.encode(fileDetail.getGenKey(), java.nio.charset.StandardCharsets.UTF_8)
        );
        log.info("apiUrl {}", apiUrl);

        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.exchange(apiUrl, HttpMethod.POST, request, String.class);
    }


    private SyncServerConfig findByServerName(String serverName){
        return syncServerConfigRepository
                .findByServerName(serverName)
                .orElseThrow(()-> new EntityNotFoundException("Config not found"));
    }


    /**
     * get facility Id
     * @Param datimId
     * @return Long
     */
//    private Long getCboProjectId(String cboProjectId){
//        return syncQueueRepository.findCboProjectId(cboProjectId);
//    }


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

    @Override
    public List<SyncCatalogue> getSyncCatalogueByCboProjects(Long implementerId, LocalDate start, LocalDate end) {

        checkIp(implementerId);

        LocalDateTime startTime = start.atStartOfDay();
        LocalDateTime endTime = end.atStartOfDay().plusMinutes(MINUTES_IN_DAY);
        log.info("StartTime: {}, End time: {}", startTime, endTime);

        //all cbo projects in an IP the user has access to
        List<Long> cboProjectIds = cboProjectService.getCboProjectIdsByUser();

        //check if project is empty
        if(cboProjectIds.isEmpty()){
            throw new EntityNotFoundException("Cbo project ids not found for this user");
        }

        List<SyncQueue> syncQueueList = syncQueueRepository.getLatestSyncRecordByCboProjectsIdsWithDates(cboProjectIds, startTime, endTime);
        //stream & get catalogue
        return syncQueueList.stream()
                .map(syncQueue -> getCatalogue(syncQueue, start, end))
                .collect(Collectors.toList());
    }


    /**
     * get Catalogue
     * @Param syncQueue
     * @Param start
     * @Param end
     * @return SyncCatalague
     */
    private SyncCatalogue getCatalogue(SyncQueue syncQueue, LocalDate start, LocalDate end){


        CboProject cboProjects = cboProjectService.getCboProjectByUid(syncQueue.getCboProjectId());
        log.info("cbo projects: {}", cboProjects.getDescription());

        SyncCatalogue syncCatalogue = setCatalogue(syncQueue);

        LocalDateTime startTime = start.atStartOfDay();
        LocalDateTime endTime = end.atStartOfDay().plusMinutes(MINUTES_IN_DAY);
        log.info("Start Time: {}, End time: {}", startTime, endTime);

        Integer success = syncQueueTrackerRepository.countFilesByQueueUuidAndStatus(Arrays.asList(processed), syncQueue.getUuid(), startTime, endTime);
        Integer error = syncQueueTrackerRepository.countFilesByQueueUuidAndStatus(Arrays.asList(errors), syncQueue.getUuid(), startTime, endTime);

        BeanUtils.copyProperties(cboProjects, syncCatalogue);

        syncCatalogue.setSuccess(success);
        syncCatalogue.setError(error);
        syncCatalogue.setSyncQueueUuid(syncQueue.getUuid());

        return syncCatalogue;
    }


    /**
     * get Sync Catalogues By Facility ID in Date Range
     * @Param facilityId
     * @Param start
     * @Param end
     * @return List<SyncCatalague>
     */
    public List<SyncCatalogue> getSyncCatalogueByCboProjectIdDateRange(String cboProjectId, LocalDate start, LocalDate end) {

        checkCboProjectId(cboProjectId);

        List<SyncQueue> syncQueueList = syncQueueRepository.findAllByCboProjectIdAndDateCreatedBetween(
                cboProjectId,
                start.atStartOfDay(),
                end.atStartOfDay().plusMinutes(MINUTES_IN_DAY));
        //stream & get catalogue
        return syncQueueList.stream()
                .map(syncQueue -> getCatalogue(syncQueue))
                .collect(Collectors.toList());
    }


    /**
     * check Org Unit Id
     * @Param orgUnitId
     */
    private void checkCboProjectId(Long cboProjectId){
        cboProjectRepository.findById(cboProjectId)
                .orElseThrow(()-> new EntityNotFoundException("orgUnit not found"));
    }





    /**
     * get Sync Catalogue By Implementer
     * @Param ipCode
     * @return List<SyncCatalague>
     */


    public List<SyncCatalogue> getSyncCatalogueByIp(Long ip) {

        checkIp(ip);

        // Fetch the CBO project IDs as Long
        List<String> cboProjectIds = cboProjectService.getCboProjectsByImplementerId(ip);
        log.info("List of Cbo projects Ids : {}", cboProjectIds);

        // Convert the Long IDs to String IDs
//        List<String> cboProjectIdStrings = cboProjectIds.stream()
//                .map(String::valueOf)
//                .collect(Collectors.toList());

        // Use the String IDs in the query
        List<SyncQueue> syncQueueList = syncQueueRepository.getLatestSyncRecordByCboProjectId(cboProjectIds);

        return syncQueueList.stream()
                .map(this::getCatalogue)
                .collect(Collectors.toList());
    }

    //getLatestSyncRecordByCboProjectIdInDateRange


    public List<SyncCatalogue> getSyncCatalogueByIpInDateRange(Long implementerId, LocalDate start, LocalDate end) {

        checkIp(implementerId);

        LocalDateTime startTime = start.atStartOfDay();
        LocalDateTime endTime = end.atStartOfDay().plusMinutes(MINUTES_IN_DAY);
        log.info("StartTime: {}, End time: {}", startTime, endTime);

        //all cbo projects in an IP the user has access to
        List<String> cboProjectIds = cboProjectService.getCboProjectsByImplementerId(implementerId);

        //check if project is empty
        if(cboProjectIds.isEmpty()){
            throw new EntityNotFoundException("Cbo project ids not found for this user");
        }

        List<SyncQueue> syncQueueList = syncQueueRepository.getLatestSyncRecordByCboProjectIdInDateRange(cboProjectIds,startTime,endTime);

        return syncQueueList.stream()
                .map(this::getCatalogue)
                .collect(Collectors.toList());

    }


    /**
     * get Sync Catalogue By CBO Project
     * @Param cboProjectId
     * @return List<SyncCatalague>
     */
    public List<SyncCatalogue> getSyncCatalogueCboProject(Long cboProjectId) {

        checkCboProject(cboProjectId);

        CboProject cboProject = cboProjectRepository.findById(cboProjectId)
                .orElseThrow(()-> new EntityNotFoundException("Cbo Project not found"));

        // Use the String IDs in the query
        List<SyncQueue> syncQueueList = syncQueueRepository.getLatestSyncRecordByCboProjectId(List.of(cboProject.getUid()));

        return syncQueueList.stream()
                .map(this::getCatalogue)
                .collect(Collectors.toList());
    }

    /**
     * getSyncQueuePerIP from current login user access
     * @return List<SyncPerIp>
     */


    private void checkCboProjectId(String uid){
        cboProjectRepository.findByUid(uid)
                .orElseThrow(()-> new EntityNotFoundException("Cbo not found"));
    }


    private void checkIp(Long ipId){
        implementerRepository.findById(ipId)
                .orElseThrow(()-> new EntityNotFoundException("Ip not found"));
    }
    private void checkCboProject(Long cboProjectId){
        cboProjectRepository.findById(cboProjectId)
                .orElseThrow(()-> new EntityNotFoundException("Cbo Project not found"));
    }


    /**
     * get Catalogue
     * @Param syncQueue
     * @return List<SyncCatalague>
     */
    private SyncCatalogue getCatalogue(SyncQueue syncQueue){

        CboProject cboProjectByUid = cboProjectService.getCboProjectByUid(syncQueue.getCboProjectId());

//        CentralPartnerMapping orgDetail = centralPartnerMappingRepository.findByFacilityId(syncQueue.getOrganisationUnitId()).orElse(null);


        SyncCatalogue syncCatalogue = setCatalogue(syncQueue);
        LocalDateTime now = LocalDateTime.now();

        Integer success = syncQueueTrackerRepository.countFilesByQueueUuidAndStatus(Arrays.asList(processed), syncQueue.getUuid(), WAY_BACK_IN_TIME, now);
        Integer error = syncQueueTrackerRepository.countFilesByQueueUuidAndStatus(Arrays.asList(errors), syncQueue.getUuid(), WAY_BACK_IN_TIME, now);

        if(cboProjectByUid != null){
            BeanUtils.copyProperties(cboProjectByUid, syncCatalogue);
        }
        syncCatalogue.setIpName(cboProjectByUid.getDescription());
        syncCatalogue.setIpCode(cboProjectByUid.getId());
        syncCatalogue.setSuccess(success);
        syncCatalogue.setError(error);
        syncCatalogue.setSyncQueueUuid(syncQueue.getUuid());
        return syncCatalogue;
    }

    /**
     * set Sync Status
     * @Param syncQueue
     * @return SyncCatalague
     */
    private SyncCatalogue setCatalogue(SyncQueue syncQueue){
        SyncCatalogue catalogue = new SyncCatalogue();
        catalogue.setSyncStatus(getSyncStatus(syncQueue));
        catalogue.setVersion(syncQueue.getVersion());
        catalogue.setLastSyncDate(syncQueue.getDateModified());
        catalogue.setSyncedBy(syncQueue.getCreatedBy());
        catalogue.setVersion(syncQueue.getVersion());

        return catalogue;

    }

    /**
     * get Sync Status
     * @Param syncQueue
     * @return String
     */
    private String getSyncStatus(SyncQueue syncQueue){
        return syncQueue.getProcessed() == 0
                ? UPLOADED : (syncQueue.getProcessed() == 1 //decrypted
                ? PROCESSING : (syncQueue.getProcessed() == -1 // decrypting
                ? PROCESSING : (syncQueue.getProcessed() == 2 //processed
                ? PROCESSED : (syncQueue.getProcessed() == -2 //Error
                ? ERROR_WHILE_PROCESSING : ERROR_WHILE_PROCESSING))));
    }



}
