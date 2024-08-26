package org.nomis.central.repository;

import org.nomis.central.domain.entity.SyncQueue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface SyncQueueRepository extends JpaRepository<SyncQueue,Long> {

    Optional<SyncQueue> findTopByIdOrderByIdDesc(Long id);

    Optional<SyncQueue> findTopByGenKey(String genKey);


    @Query(value = "SELECT * from sync_queue sq " +
            "INNER JOIN (select max(id)id, cbo_project_id from sync_queue b " +
            "GROUP BY cbo_project_id)s on s.id=sq.id and s.cbo_project_id=sq.cbo_project_id " +
            "where sq.cbo_project_id IN (?1) ", nativeQuery = true)
    List<SyncQueue> getLatestSyncRecordByFacilityIds(List<Long> facilityId);


}
