package org.nomis.central.repository;

import org.nomis.central.domain.entity.SyncQueue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SyncQueueRepository extends JpaRepository<SyncQueue,Long> {

    Optional<SyncQueue> findTopByIdOrderByIdDesc(Long id);

    Optional<SyncQueue> findTopByGenKey(String genKey);


//    @Query(value = "SELECT * from sync_queue sq " +
//            "INNER JOIN (select max(id)id, cbo_project_id from sync_queue b " +
//            "GROUP BY cbo_project_id)s on s.id=sq.id and s.cbo_project_id=sq.cbo_project_id " +
//            "where sq.cbo_project_id IN (?1) ", nativeQuery = true)

    @Query(value = "SELECT T1.*FROM sync_queue AS T1 LEFT JOIN sync_queue AS T2 ON(\n" +
            "    T2.ID = T1.ID \n" +
            "    AND T2.date_created > T1.date_created\n" +
            ")WHERE T2.ID IS NULL limit 1", nativeQuery = true)
    List<SyncQueue> getLatestSyncRecordByCboProjectId(@Param("cboProjectIds") List<String> cboProjectIds);


    @Query(value = "SELECT * from sync_queue sq " +
            "INNER JOIN (select max(id)id, organisation_unit_id from sync_queue b " +
            " WHERE b.organisation_unit_id IN (?1) AND date_created >= ?2 AND date_created <= ?3 " +
            "GROUP BY organisation_unit_id)s on s.id=sq.id and s.organisation_unit_id=sq.organisation_unit_id ", nativeQuery = true)
    List<SyncQueue> getLatestSyncRecordByFacilityIdsWithDates(List<Long> facilityId, LocalDateTime start, LocalDateTime end);





//    @Query(value = "SELECT * from sync_queue sq " +
//            "INNER JOIN (select max(id)id, cbo_project_id from sync_queue b " +
//            "GROUP BY cbo_project_id)s on s.id=sq.id and s.cbo_project_id=sq.cbo_project_id " +
//            "where sq.cbo_project_id IN (:facilityIds)", nativeQuery = true)
//    List<SyncQueue> getLatestSyncRecordByCboProjectId(@Param("facilityIds") List<String> facilityIds);





}
