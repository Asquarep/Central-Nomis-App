package org.nomis.central.service;


import org.nomis.central.domain.dto.SyncQueueDto;
import org.nomis.central.domain.dto.SyncQueueTrackerDto;
import org.nomis.central.domain.entity.SyncQueueTracker;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface SyncQueueService {

    SyncQueueDto getAllSyncQueueById(Long syncQueueId);

    List<SyncQueueTracker> getAllSyncQueueByCboProjectId(String cboProjectId, Boolean recent);

    List<SyncQueueTrackerDto> getAllTrackerForCboProjectAndQueue(UUID historyUuid);

    List<SyncQueueTrackerDto> getAllSyncQueueTrackersByQueueId(UUID queueUuid);

    List<SyncQueueTrackerDto> getAllTrackerForCboProjectBySyncQueueUuid(UUID syncQueueUuid);

    ResponseEntity<Set<String>> getNumberOfFilesSynced(String genKey);

//    ResponseEntity<String> forwardAppKeyForValidation(String appKey, String datimId);


}
