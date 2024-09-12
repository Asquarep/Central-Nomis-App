package org.nomis.central.repository;

import org.nomis.central.domain.dto.SyncPerFacility;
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

    List<SyncQueue> findAllByCboProjectIdAndDateCreatedBetween(String cboProjectId, LocalDateTime start, LocalDateTime end);


//    @Query(value = "SELECT cbo_project_id  FROM central_partner_mapping where cbo_project_id = ?1", nativeQuery = true)
//    Long getFacilityId(String cbo_project_id);


    @Query(value = "SELECT sq.* from sync_queue sq " +
            "INNER JOIN (select max(id)id, cbo_project_id from sync_queue b " +
            "GROUP BY cbo_project_id)s on s.id=sq.id and s.cbo_project_id=sq.cbo_project_id " +
            "where sq.cbo_project_id IN (?1) ", nativeQuery = true)
    List<SyncQueue> getLatestSyncRecordByCboProjectId(@Param("cboProjectIds") List<String> cboProjectIds);

    @Query(value = "SELECT sq.* from sync_queue sq " +
            "INNER JOIN (select max(id)id, cbo_project_id from sync_queue b " +
            "GROUP BY cbo_project_id)s on s.id=sq.id and s.cbo_project_id=sq.cbo_project_id " +
            "where sq.cbo_project_id IN (?1) " +
            "AND sq.date_created > ?2 AND sq.date_created <= ?3 ", nativeQuery = true)
    List<SyncQueue> getLatestSyncRecordByCboProjectIdInDateRange(List<String> cboProjectIds,LocalDateTime start, LocalDateTime end);


    @Query(value = "SELECT (select count(*) from cbo_project where implementer_id = cpm.implementer_id) as expectedcount,  \n" +
            "            COUNT(DISTINCT(cbo_project_id)) AS facilityCount,  \n" +
            "            ip.name AS IpName, cpm.implementer_id AS IpCode  \n" +
            "            FROM sync_queue sq  \n" +
            "            INNER JOIN cbo_project cpm ON cpm.uid=sq.cbo_project_id  \n" +
            "            INNER JOIN (select implementer_id, count(id) as count from cbo_project group by implementer_id) expected_cpm  \n" +
            "            on expected_cpm.implementer_id = cpm.implementer_id  \n" +
            " join implementer ip on cpm.implementer_id = ip.id\n" +
            "         WHERE cbo_project_id IN (?1) \n" +
            " AND sq.date_created > ?2 AND sq.date_created <= ?3  \n" +
            "         GROUP BY ip.name, cpm.id, cpm.implementer_id ", nativeQuery = true)
    List<SyncPerIp> getSyncQueuePerIpAndDateRange(List<String> cboProjectId, LocalDateTime start, LocalDateTime end);


    @Query(value = "SELECT COUNT(DISTINCT(sq.id)) AS facilityCount, cpm.facility_name AS facilityName, cpm.facility_id AS facilityId " +
            "         FROM sync_queue sq " +
            "         INNER JOIN central_partner_mapping cpm ON cpm.facility_id=sq.organisation_unit_id " +
            "         WHERE organisation_unit_id IN (?1) AND date_created > ?2 AND date_created <= ?3 " +
            "         GROUP BY cpm.facility_name, cpm.facility_id", nativeQuery = true)
    List<SyncPerFacility> getSyncQueuePerFacilityAndDateRange(List<String> orgUnitId, LocalDateTime start, LocalDateTime end);



    @Query(value = "SELECT * from sync_queue sq " +
            "INNER JOIN (select max(id)id, cbo_project_Id from sync_queue b " +
            " WHERE b.cbo_project_Id IN (?1) AND date_created >= ?2 AND date_created <= ?3 " +
            "GROUP BY cbo_project_Id)s on s.id=sq.id and s.cbo_project_Id=sq.cbo_project_Id ", nativeQuery = true)
    List<SyncQueue> getLatestSyncRecordByCboProjectsIdsWithDates(List<Long> cboProjectId, LocalDateTime start, LocalDateTime end);

//    Long findCboProjectId(String cboProjectId);


//    @Query(value = "SELECT * from sync_queue sq " +
//            "INNER JOIN (select max(id)id, cbo_project_id from sync_queue b " +
//            "GROUP BY cbo_project_id)s on s.id=sq.id and s.cbo_project_id=sq.cbo_project_id " +
//            "where sq.cbo_project_id IN (:facilityIds)", nativeQuery = true)
//    List<SyncQueue> getLatestSyncRecordByCboProjectId(@Param("facilityIds") List<String> facilityIds);





}
