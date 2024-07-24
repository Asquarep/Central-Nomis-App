package org.nomis.central.repository;

import org.nomis.central.domain.entity.OrganisationUnitHierarchy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrganisationUnitHierarchyRepository extends JpaRepository<OrganisationUnitHierarchy, Long> {

    @Query(value = "SELECT * FROM organisation_unit_hierarchy WHERE parent_organisation_unit_id = ?1 AND organisation_unit_level_id = ?2 ", nativeQuery = true)
    Page<OrganisationUnitHierarchy> findAllByParentOrganisationUnitIdAndOrganisationUnitLevelId(Long parent_org_unit_id, Long org_unit_level_id, Pageable pageable);
}
