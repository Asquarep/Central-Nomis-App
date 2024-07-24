package org.nomis.central.repository;

import org.nomis.central.domain.entity.CaseManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface CaseManagerRepository extends JpaRepository<CaseManager, Long> {

    List<CaseManager> findAllByArchived(int archived);
    Page<CaseManager> findAllByArchived(int archived, Pageable pageable);

    @Query(value = "SELECT CASE WHEN COUNT(d) > 0 THEN TRUE ELSE FALSE END FROM public.case_manager d " +
            "WHERE d.first_name = ?1 and last_name = ?2 and phone_number = ?3 and cbo_project_id = ?4", nativeQuery = true)
    Boolean managerExists(String firstName, String lastName, String phoneNumber, Long cboProjectId);

    List<CaseManager> findByCboProjectId(Long cboProjectId);
    Page<CaseManager> findByCboProjectId(Long cboProjectId, Pageable pageable);
    @Query(value = "SELECT * FROM public.case_manager h WHERE (h.first_name ilike ?1 " +
            "OR h.last_name ilike ?1 OR h.designation ilike ?1 " +
            "OR h.phone_number ilike ?1 OR h.gender ilike ?1) " +
            "AND archived = ?2", nativeQuery = true)
    Page<CaseManager> findAllByArchivedAndSearchParameterOrderByIdDesc(String search, int archived, Pageable pageable);

    @Query(value = "SELECT id, first_name, last_name, designation, phone_number, gender, archived, cbo_project_id, " +
            "cbo_id, created_by, date_created, modified_by, date_modified, uid " +
            "FROM public.case_manager WHERE id != ?1 AND archived = ?2 ", nativeQuery = true)
    List<CaseManager> findOtherCaseManagers(Long caseManagerId, int archived);

    List<CaseManager> findByIdNotAndArchived(Long caseManagerId, int archived);

    Page<CaseManager> findByIdNotAndArchived(Long caseManagerId, int archived, Pageable pageable);

    List<CaseManager> findAllByArchivedOrderByIdAsc(int archived);

   // @Query(value = "select a from public.case_manager a where a.dateModified >= ?1", nativeQuery = true)
    List<CaseManager> findByDateModifiedAfter(Date lastExtractionDate);

    @Query(value = "SELECT id, first_name, last_name, designation, phone_number, gender, archived, cbo_project_id, " +
            "cbo_id, created_by, date_created, modified_by, date_modified, uid " +
            "FROM public.case_manager WHERE designation = ?1 AND archived = ?2 ", nativeQuery = true)
    Page<CaseManager> findByDesignation(String designation, int archived, Pageable pageable);

    @Query(value = "SELECT id, first_name, last_name, designation, phone_number, gender, archived, cbo_project_id, \n" +
            "cbo_id, created_by, date_created, modified_by, date_modified, uid \n" +
            "FROM public.case_manager where designation in  ('Assessor','Case_manager','Case_worker','Volunteer','assessor','case_manager','case_worker','volunteer') \n" +
            "AND archived = ?1 ", nativeQuery = true)
    Page<CaseManager> findByAnyOfTheDesignations(int archived, Pageable pageable);

//    @Query(value = "SELECT id, first_name, last_name, designation, phone_number, gender, archived, cbo_project_id, cbo_id, created_by, date_created, modified_by, date_modified, cast(uid as varchar) FROM public.case_manager WHERE (designation = 'Assessor' or  designation = 'Assessor' or designation = 'Assessor' or designation = 'Case_manager' or designation = 'Case_worker' or designation = 'Volunteer' or designation = 'assessor' or designation = 'case_manager' or designation = 'case_worker' or designation ='volunteer')", nativeQuery = true)
//    Page<CaseManager> findByAnyOfTheDesignations(int archived, Pageable pageable);

}
