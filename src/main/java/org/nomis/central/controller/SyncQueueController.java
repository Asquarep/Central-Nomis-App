package org.nomis.central.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.SyncQueueDto;
import org.nomis.central.domain.dto.SyncQueueTrackerDto;
import org.nomis.central.domain.entity.SyncQueueTracker;
import org.nomis.central.service.SyncPerIp;
import org.nomis.central.service.SyncQueueService;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@RequiredArgsConstructor
@Slf4j
@RestController
public class SyncQueueController {

    private final SyncQueueService syncQueueService;
    private static final String BASE_URL_V1 = "/api/v1/sync-queue";


    @GetMapping(value = BASE_URL_V1 + "/{id}")
    public ResponseEntity<SyncQueueDto> getSyncQueue(@PathVariable Long id){
        return ResponseEntity.ok(syncQueueService.getAllSyncQueueById(id));
    }

    @GetMapping(value = BASE_URL_V1 + "/tracker")
    public ResponseEntity<List<SyncQueueTracker>> getSyncQueuePerFacility(@RequestParam String cboProjectId, @RequestParam(required = false) Boolean recent){
        return ResponseEntity.ok(syncQueueService.getAllSyncQueueByCboProjectId(cboProjectId, recent));
    }


    @GetMapping(value = BASE_URL_V1 + "/tracker/{historyUuid}")
    public ResponseEntity<List<SyncQueueTrackerDto>> getAllTrackerForCboProjectAndQueue(@PathVariable UUID historyUuid){
        return ResponseEntity.ok(syncQueueService.getAllTrackerForCboProjectAndQueue(historyUuid));
    }

    @GetMapping(value = BASE_URL_V1 + "/tracker/queue")
    public ResponseEntity<List<SyncQueueTrackerDto>> getAllSyncedByQueueId(@RequestParam UUID queueUuid){
        return ResponseEntity.ok(syncQueueService.getAllSyncQueueTrackersByQueueId(queueUuid));
    }

    @GetMapping(value = BASE_URL_V1 + "/tracker/queue/{queueUuid}")
    public ResponseEntity<List<SyncQueueTrackerDto>> getAllTrackerForCboProjectBySyncQueueUuid(@PathVariable UUID queueUuid){
        return ResponseEntity.ok(syncQueueService.getAllTrackerForCboProjectBySyncQueueUuid(queueUuid));
    }

    // TODO Move these back to the top of sync controller, after upload

    @GetMapping(value = BASE_URL_V1 + "/count/ip")
    public ResponseEntity<List<SyncPerIp>> getSyncQueueCount(){
        return ResponseEntity.ok(syncQueueService.getSyncQueuePerIP());
    }

    @GetMapping(value = BASE_URL_V1 + "/count/ip/date-range")
    public ResponseEntity<List<SyncPerIp>> getSyncQueuePerIPByDateRange(@RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate start,
                                                                        @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate end){
        return ResponseEntity.ok(syncQueueService.getSyncQueuePerIPByDateRange(start,end));
    }


    @GetMapping(BASE_URL_V1 + "/sync-queue-tracker/page-query")
    public ResponseEntity<PageDTO> pageQuerySyncQueueTracker(Pageable pageable) {
        return ResponseEntity.ok(syncQueueService.getPageQuerySyncQueueTracker(pageable));
    }


    @GetMapping(BASE_URL_V1 + "/sync-queue/page-query")
    public ResponseEntity<PageDTO> pageQuerySyncQueue(Pageable pageable) {
        return ResponseEntity.ok(syncQueueService.getPageQuerySyncQueue(pageable));
    }



}
