package org.nomis.central.repository;

import org.nomis.central.domain.entity.SyncQueue;
import org.nomis.central.service.SyncPerIp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SyncQueueRepository extends JpaRepository<SyncQueue,Long> {

    Optional<SyncQueue> findTopByIdOrderByIdDesc(Long id);

    Optional<SyncQueue> findTopByGenKey(String genKey);


    @Query(value = "SELECT sq.* from sync_queue sq " +
            "INNER JOIN (select max(id)id, cbo_project_id from sync_queue b " +
            "GROUP BY cbo_project_id)s on s.id=sq.id and s.cbo_project_id=sq.cbo_project_id " +
            "where sq.cbo_project_id IN (?1) ", nativeQuery = true)

//    @Query(value = "SELECT T1.*FROM sync_queue AS T1 LEFT JOIN sync_queue AS T2 ON(\n" +
//            "    T2.ID = T1.ID \n" +
//            "    AND T2.date_created > T1.date_created\n" +
//            ")WHERE T2.ID IS NULL limit 1", nativeQuery = true)
    List<SyncQueue> getLatestSyncRecordByCboProjectId(@Param("cboProjectIds") List<String> cboProjectIds);

    @Query(value = "SELECT (select count(*) from cbo_project where implementer_id = cpm.implementer_id) as expectedcount,  \n" +
            "            COUNT(DISTINCT(cbo_project_id)) AS facilityCount,  \n" +
            "            ip.name AS IpName, cpm.implementer_id AS IpCode  \n" +
            "            FROM sync_queue sq  \n" +
            "            INNER JOIN cbo_project cpm ON cpm.uid=sq.cbo_project_id  \n" +
            "            INNER JOIN (select implementer_id, count(id) as count from cbo_project group by implementer_id) expected_cpm  \n" +
            "            on expected_cpm.implementer_id = cpm.id  \n" +
            " join implementer ip on cpm.implementer_id = ip.id\n" +
            "         WHERE cbo_project_id IN (?1) \n" +
            " AND sq.date_created > ?2 AND sq.date_created <= ?3  \n" +
            "         GROUP BY ip.name, cpm.id, cpm.implementer_id ", nativeQuery = true)
    List<SyncPerIp> getSyncQueuePerIpAndDateRange(List<String> orgUnitId, LocalDateTime start, LocalDateTime end);





//    @Query(value = "SELECT * from sync_queue sq " +
//            "INNER JOIN (select max(id)id, cbo_project_id from sync_queue b " +
//            "GROUP BY cbo_project_id)s on s.id=sq.id and s.cbo_project_id=sq.cbo_project_id " +
//            "where sq.cbo_project_id IN (:facilityIds)", nativeQuery = true)
//    List<SyncQueue> getLatestSyncRecordByCboProjectId(@Param("facilityIds") List<String> facilityIds);





}
