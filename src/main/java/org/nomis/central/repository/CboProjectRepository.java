package org.nomis.central.repository;

import org.nomis.central.domain.entity.CboProject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CboProjectRepository extends JpaRepository<CboProject, Long>, JpaSpecificationExecutor {

    List<CboProject> findAllByCboIdAndDonorIdAndArchived(Long cboId, Long donorId, int archived);

    Optional<CboProject> findByCboIdAndDonorIdAndImplementerIdAndArchived(Long cboId, Long donorId, Long implementer, int archived);

    Optional<CboProject> findTopByCboIdAndDonorIdAndImplementerIdAndArchivedOrderByIdDesc(Long cboId, Long donorId, Long implementerId, int archived);

    List<CboProject> findAllByArchived(int archived);

    @Query(value = "SELECT * FROM cbo_project where archived = ?1 ", nativeQuery = true)
    Page<CboProject> findAllByArchived( int archived, Pageable pageable);

    @Query(value = "SELECT cp.* FROM cbo_project cp JOIN application_user_cbo_project aucp ON aucp.cbo_project_id = cp.id " +
            "WHERE aucp.application_user_id = :userId AND cp.archived = :archived", nativeQuery = true)
    Page<CboProject> findByUserIdAndArchived(@Param("userId") Long userId, @Param("archived") int archived, Pageable pageable);

    @Query(value = "SELECT * FROM public.cbo_project WHERE cbo_id IN (?1) " +
            "AND donor_id IN (?2) AND implementer_id IN (?3) " +
            "AND archived=0 ORDER BY id DESC", nativeQuery = true)
    Page<CboProject> findAllCboProjects(List<Long> cboId, List<Long> donorId,
                                                                List<Long> implementerId, Pageable pageable);

    List<CboProject> findAllByCboIdAndArchived(Long cboId, int archived);

    @Query(value = "select * from cbo_project where implementer_id = ?1 ", nativeQuery = true)
    List<CboProject> findByImplementerId(Long ipId);

    @Query(value = "SELECT cp.* FROM cbo_project cp JOIN application_user_cbo_project aucp ON aucp.cbo_project_id = cp.id " +
            "WHERE aucp.application_user_id = :userId AND cp.archived = :archived", nativeQuery = true)
    List<CboProject> findByUserIdAndArchivedStatus(@Param("userId") Long userId, @Param("archived") int archived);

    Optional<CboProject> findByIdAndArchived(Long id, int archived);

    Optional<CboProject> findByUidAndArchived(String uid, int archived);

    Optional<CboProject> findByUid(String uid);


    Optional<CboProject> findByDescription(String description);

    /*@Query(value = "SELECT id, description FROM cbo_project WHERE archived=0", nativeQuery = true)
    List getAllCboProjectIdAndDescription();*/

    @Query(value = "SELECT CASE WHEN COUNT(d) > 0 THEN TRUE ELSE FALSE END FROM public.cbo d WHERE ARCHIVED = 0", nativeQuery = true)
    Boolean nameExists(String name);

    @Query(value = "SELECT c.name FROM public.cbo c JOIN public.cbo_project p ON p.cbo_id = c.id WHERE p.id = ?1", nativeQuery = true)
    Optional<String> getCboByCboProjectId(Long cboProjectId);

    //List<CboProject> findByUid(String code);
}

