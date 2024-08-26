package org.nomis.central.repository;

import org.nomis.central.domain.entity.SyncQueueTracker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SyncQueueTrackerRepository extends JpaRepository<SyncQueueTracker,Long> {

    List<SyncQueueTracker> findAllByCboProjectIdOrderByIdDesc(String cboProjectId);

    List<SyncQueueTracker> findAllByHistoryUuidOrderByIdDesc(UUID historyUuid);

    List<SyncQueueTracker> findAllByQueueUuid(UUID queueUuid);

    List<SyncQueueTracker> findAllByQueueUuidOrderByIdDesc(UUID queueUuid);

    List<SyncQueueTracker> findAllByCboProjectIdAndQueueUuidOrderByIdDesc(String cboProjectId, UUID syncQueueUuid);

    @Query(value = "SELECT * FROM sync_queue_tracker where file_name=?1 " +
            "and cbo_project_id=?2 LIMIT 1", nativeQuery = true)
    Optional<SyncQueueTracker> checkSyncQueueTrackerFile(String fileName, String cboProjectId);


}
