package org.nomis.central.repository;

import org.nomis.central.domain.entity.Cbo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CboRepository extends JpaRepository<Cbo, Long> {

    Optional<Cbo> findByNameAndArchived(String name, int archived);

    List<Cbo> findAllByArchivedOrderByNameAsc(int archived);
    Page<Cbo> findAllByArchivedOrderByNameAsc(int archived, Pageable pageable);

    @Query(value = "SELECT id FROM public.cbo WHERE archived=0", nativeQuery = true)
    List<Long> findAllId();

    boolean existsByCode(String code);
    @Query(value = "SELECT distinct id, name, description, code, created_by, " +
            "date_created, modified_by, date_modified, archived, uid FROM cbo " +
            "WHERE id in (select cbo_id from cbo_project " +
            "where id = ?1) and archived=?2", nativeQuery = true)
    Optional<Cbo> getCboByCboProjectId(Long cboProjectId, int archived);
    @Query(value = "SELECT distinct id, name, description, code, created_by, " +
            "date_created, modified_by, date_modified, archived, uid FROM cbo " +
            "WHERE id in (select cbo_id from cbo_project " +
            "where id = ?1) and archived=?2", nativeQuery = true)
    List<Cbo> getAllCboByCboProjectId(Long cboProjectId, int archived);

    @Query(value = "SELECT CASE WHEN COUNT(d) > 0 THEN TRUE ELSE FALSE END FROM cbo d " +
            "WHERE d.name = ?1 and ARCHIVED = 0", nativeQuery = true)
    Boolean nameExists(String name);

}

