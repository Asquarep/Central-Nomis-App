package org.nomis.central.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.SyncFileDTO;
import org.nomis.central.domain.entity.SyncQueueTracker;
import org.nomis.central.domain.entity.SyncServerConfig;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.SyncQueueRepository;
import org.nomis.central.repository.SyncQueueTrackerRepository;
import org.nomis.central.repository.SyncServerConfigRepository;
import org.nomis.central.utils.DateUtility;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

import static org.nomis.central.utils.ConstantUtility.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class ServerApiJobs {

    private static final String FILE_PROCESSING_STATUS_API = "/api/v1/sync-file/file-processing-status?cbo_project_id=";
    private static final String PATIENT_COUNT_API = "/api/v1/partner-mapping/facility-patient-count";
    private final SyncServerConfigRepository syncServerConfigRepository;
    private static final String FILE_SERVER = "file-server";


    private final SyncQueueTrackerRepository syncQueueTrackerRepository;

    private final SyncQueueRepository syncQueueRepository;


    private final DateUtility dateUtility;


    @Scheduled(fixedRate = 150000) //15,0000 milliseconds = 15 minutes
    public void checkForFileStatus() {

        ObjectMapper mapper = dateUtility.configureObjectMapper();
        SyncServerConfig syncServerConfig = checkFileServerConfig();

        List<String> syncQueueTrackerIds = syncQueueTrackerRepository.checkForFileStatusForFacility(PROCESSED);

        for(String cboProjectId : syncQueueTrackerIds) {

            SyncQueueTracker tracker = syncQueueTrackerRepository.findByCboProjectId(cboProjectId)
                    .orElseThrow(() -> new EntityNotFoundException("cboProjectId not found" ));

            HttpHeaders headers = new HttpHeaders();
            ResponseEntity<List> responseEntity;
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

            HttpEntity<String> entity = new HttpEntity<>(headers);


            String apiUrl = syncServerConfig.getUrl() + FILE_PROCESSING_STATUS_API + tracker.getCboProjectId();
            log.info("apiUrl {}", apiUrl);
            RestTemplate restTemplate = new RestTemplate();

            try {
                responseEntity = restTemplate.exchange(apiUrl, HttpMethod.GET, entity, List.class);
                //if no error
                if (responseEntity.getStatusCode() == HttpStatus.OK) {
                    log.info("response successful...");
                    List<SyncFileDTO> syncFileDTOS = mapper.convertValue(responseEntity.getBody(),
                            new TypeReference<List<SyncFileDTO>>(){}
                    );

                    log.info("sync File response size is {}", syncFileDTOS.size());

                    syncFileDTOS.stream()
                            .map(syncFileDTO -> getSyncQueueTracker(cboProjectId, syncFileDTO))
                            .collect(Collectors.toList());
                } else {
                    log.info("responseEntity not successful {}", responseEntity.getBody());
                }
            } catch (HttpClientErrorException e) {
                log.error("HTTP error occurred: {}", e.getMessage());
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }



    /**
     * get Sync Queue Tracker
     * @Param facilityId
     * @Param syncFileDTO
     * @return SyncQueueTracker
     */
    private SyncQueueTracker getSyncQueueTracker(String cboProjectId, SyncFileDTO syncFileDTO) {
        SyncQueueTracker tracker = syncQueueTrackerRepository
                .findByFacilityIdAndFileName(cboProjectId, syncFileDTO.getFileName())
                .orElse(null);
        if(tracker != null){
            tracker.setStatus(getSyncStatus(syncFileDTO.getProcessed()));
            if(syncFileDTO.getIngestErrorMessage() != null && !syncFileDTO.getIngestErrorMessage().isEmpty())tracker.setErrorMessage(syncFileDTO.getIngestErrorMessage());
            syncQueueTrackerRepository.save(tracker);
        }
        return tracker;
    }


    /**
     * get Sync Status
     * @Param processed
     * @return String
     */
    private String getSyncStatus(Integer processed){
        return processed == 0 ? UPLOADED : (processed == 1 || processed == -1
                ? PROCESSING : (processed == 2
                ? PROCESSED : (processed == -2
                ? ERROR_WHILE_PROCESSING : null)));
    }





    private SyncServerConfig checkFileServerConfig(){
        return syncServerConfigRepository
                .findByServerName(FILE_SERVER)
                .orElseThrow(()-> new EntityNotFoundException("Config not found"));
    }
}
