package org.nomis.central.repository;

import org.nomis.central.domain.entity.SyncQueueTracker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SyncQueueTrackerRepository extends JpaRepository<SyncQueueTracker,Long> {

    List<SyncQueueTracker> findAllByCboProjectIdOrderByIdDesc(String cboProjectId);

    List<SyncQueueTracker> findAllByHistoryUuidOrderByIdDesc(UUID historyUuid);

    List<SyncQueueTracker> findAllByQueueUuid(UUID queueUuid);

    List<SyncQueueTracker> findAllByQueueUuidOrderByIdDesc(UUID queueUuid);



    List<SyncQueueTracker> findAllByCboProjectIdAndQueueUuidOrderByIdDesc(String cboProjectId, UUID syncQueueUuid);

    @Query(value = "SELECT * from sync_queue_tracker WHERE cbo_project_id = ?1 AND file_name=?2 LIMIT 1", nativeQuery = true)
    Optional<SyncQueueTracker> findByFacilityIdAndFileName(String cboProjectId, String fileName);

    @Query(value = "SELECT distinct cbo_project_id FROM sync_queue_tracker " +
            "WHERE status != ?1 and cbo_project_id is not null", nativeQuery = true)
    List<String> checkForFileStatusForFacility(String status);

    @Query(value = "SELECT * FROM sync_queue_tracker where file_name=?1 " +
            "and cbo_project_id=?2 LIMIT 1", nativeQuery = true)
    Optional<SyncQueueTracker> checkSyncQueueTrackerFile(String fileName, String cboProjectId);


    @Query(value = "SELECT count(id) FROM sync_queue_tracker " +
            "WHERE status IN (?1) AND sync_queue_uuid=?2 AND time_created > ?3 AND time_created <= ?4", nativeQuery = true)
    Integer countFilesByQueueUuidAndStatus(List<String> status, UUID queueUuid, LocalDateTime start, LocalDateTime end);


    Optional<SyncQueueTracker> findTopByFileNameAndCboProjectId(String fileName,String cboProjectId1);

    Optional<SyncQueueTracker> findByCboProjectId(String cboProjectId);
}
