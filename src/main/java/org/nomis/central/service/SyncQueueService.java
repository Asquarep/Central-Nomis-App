package org.nomis.central.service;


import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.SyncQueueDto;
import org.nomis.central.domain.dto.SyncQueueTrackerDto;
import org.nomis.central.domain.entity.SyncQueueTracker;
import org.springframework.data.domain.Pageable;


import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface SyncQueueService {
    SyncQueueDto getAllSyncQueueById(Long syncQueueId);
    List<SyncQueueTracker> getAllSyncQueueByCboProjectId(String cboProjectId, Boolean recent);
    List<SyncQueueTrackerDto> getAllTrackerForCboProjectAndQueue(UUID historyUuid);
    List<SyncQueueTrackerDto> getAllSyncQueueTrackersByQueueId(UUID queueUuid);
    List<SyncQueueTrackerDto> getAllTrackerForCboProjectBySyncQueueUuid(UUID syncQueueUuid);
    List<SyncPerIp> getSyncQueuePerIP();
    List<SyncPerIp> getSyncQueuePerIPByDateRange(LocalDate start, LocalDate end);
    PageDTO getPageQuerySyncQueueTracker(Pageable pageable);
    PageDTO getPageQuerySyncQueue(Pageable pageable);
}
