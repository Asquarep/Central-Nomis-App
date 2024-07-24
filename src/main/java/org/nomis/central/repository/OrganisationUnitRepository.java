package org.nomis.central.repository;

import org.nomis.central.domain.entity.OrganisationUnit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface OrganisationUnitRepository extends JpaRepository<OrganisationUnit, Long> {

    Optional<OrganisationUnit>findByName(String organizationName);
    List<OrganisationUnit> findAllOrganisationUnitByParentOrganisationUnitIdAndArchived(Long id, int archived);

    List<OrganisationUnit> findAllByParentOrganisationUnitIdAndOrganisationUnitLevelId(Long parentOrgUnitId, Long orgUnitLevelId);

    @Query(value = "SELECT * from public.organisation_unit WHERE parent_organisation_unit_id = (select id from public.organisation_unit where name = ?1 " +
            "AND parent_organisation_unit_id = ?2)  AND organisation_unit_level_id = ?3 ", nativeQuery = true)
    List<OrganisationUnit> getOrganisationUnitByStateNameAndOrganisationUnitLevelId(String parentOrgUnitName, Long parentOrgUnitLevelId, Long orgUnitLevelId);

    @Query(value = "SELECT * FROM public.organisation_unit fac WHERE parent_organisation_unit_id IN ( " +
            "SELECT id FROM public.organisation_unit WHERE parent_organisation_unit_id = ?1 AND archived = 0 " +
            "AND organisation_unit_level_id = 3 ) AND organisation_unit_level_id = 5", nativeQuery = true)
    List<OrganisationUnit> getFacilityBySate(Long stateId);

    Optional<OrganisationUnit> findByNameAndParentOrganisationUnitIdAndArchived(String name, Long parentOrganisationUnitId, int archived);

    Optional<OrganisationUnit> findByIdAndArchived(Long id, int archived);

    List<OrganisationUnit> findAllByArchivedOrderByIdAsc(int unarchived);

    List<OrganisationUnit> findAllByOrganisationUnitLevelIdOrderByNameAsc(Long organisationUnitLevelId);
    Page<OrganisationUnit> findAllByOrganisationUnitLevelIdOrderByNameAsc(Long organisationUnitLevelId, Pageable pageable);

    @Query(value = "SELECT id from public.organisation_unit WHERE name ilike ?1" +
            " AND description ilike '%local%'AND " +
            "parent_organisation_unit_id = (SELECT id from public.organisation_unit WHERE name = ?2 " +
            "AND organisation_unit_level_id=2)", nativeQuery = true)
    Long findByOrganisationDetails(String parentOrganisationUnitName, String parentsParentOrganisationUnitName);

    Optional<OrganisationUnit> findByNameAndArchived(String organisationUnitName, int archived);

    Optional<OrganisationUnit> findByNameAndArchivedAndOrganisationUnitLevelId(String name, Integer archived, Long organisationUnitLevelId);

    @Query(value = "SELECT id from public.organisation_unit WHERE parent_organisation_unit_id = ?1 " +
            "AND archived = 0", nativeQuery = true)
    List<Long> findAllOrganisationUnitIdByParentOrganisationUnitId(Long parentOrganisationUnitId);

    @Query(value = "SELECT * from public.organisation_unit WHERE parent_organisation_unit_id = ?1 " +
            "AND archived = 0 LIMIT 1", nativeQuery = true)
    OrganisationUnit findOneOrganisationUnitByParentOrganisationUnitId(Long parentOrganisationUnitId);

    @Query(value = "SELECT id FROM public.organisation_unit WHERE archived=0 AND organisation_unit_level_id=4", nativeQuery = true)
    List<Long> findAllId();

    @Query(value = "SELECT * from public.organisation_unit WHERE organisation_unit_level_id = ?1" +
            " AND name ilike ?2 ", nativeQuery = true)
    Page<OrganisationUnit> findAllByOrganisationByLevelAndNameOrdOrderByName(Long organisationUnitLevelId, String organisationUnitName, Pageable pageable);

    @Query(value = "SELECT * FROM public.organisation_unit WHERE id " +
            "IN (SELECT organisation_unit_id FROM public.cbo_project_location " +
            "WHERE cbo_project_id=?1 AND archived = 0)", nativeQuery = true)
    List<OrganisationUnit> findAllByCboProjectId(Long cboProjectId);

    @Query(value = "SELECT * FROM organisation_unit WHERE id IN" +
            "(SELECT parent_organisation_unit_id FROM public.organisation_unit " +
            "WHERE id IN (SELECT organisation_unit_id FROM public.cbo_project_location " +
            "WHERE cbo_project_id=?1 AND archived = 0))", nativeQuery = true)
    List<OrganisationUnit> findStateByCboProjectId(Long cboProjectId);

    @Query(value = "SELECT * FROM public.organisation_unit WHERE parent_organisation_unit_id = ?1 " +
            "AND id IN (SELECT organisation_unit_id FROM public.cbo_project_location " +
            "WHERE cbo_project_id=?2 AND archived = 0)", nativeQuery = true)
    List<OrganisationUnit> findLgaByStateIdAndCboProjectId(Long stateId, Long cboProjectId);


    //TODO: optimize to only give necessary fields ie id and name
    @Query(value = "SELECT * FROM public.organisation_unit ou WHERE ou.organisation_unit_level_id = ?1 " +
            "AND ou.archived = ?2", nativeQuery = true)
    List<OrganisationUnit> findByOrganisationsByLevel(Long organisationUnitLevelId, int archived);

    @Query(value = "SELECT * FROM public.organisation_unit WHERE organisation_unit_level_id in (2,3)", nativeQuery = true)
    List<OrganisationUnit> getStateAndLga();

    @Query(value = "SELECT * FROM public.organisation_unit WHERE name = ?1 AND parent_organisation_unit_id = ?2 AND archived = 0", nativeQuery = true)
    Optional<OrganisationUnit> findByNameAndParentOrganisationUnitId(String name, Long parentOrganisationUnitId);

    @Query(value = "SELECT max(id) From public.organisation_unit", nativeQuery = true)
    Long getMaxOrganisationUnitId();

//    Page<OrganisationUnitHierarchy> findAllByParentOrganisationUnitIdAndOrganisationUnitLevelId(Long parent_org_unit_id, Long org_unit_level_id, Pageable pageable);

}
