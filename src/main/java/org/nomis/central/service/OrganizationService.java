package org.nomis.central.service;

import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.OrganizationRequest;
import org.nomis.central.domain.dto.OrganizationResponse;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.OrganisationUnitHierarchy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface OrganizationService {

    ApiResponse createOrganization(OrganizationRequest request);

    Page<OrganisationUnitHierarchy> getOrganisationUnitHierarchies(Long parent_org_unit_id, Long org_unit_level_id, Pageable pageable);

    List<OrganizationResponse> getOrganisationUnitSubsetByParentOrganisationUnitIdAndOrganisationUnitLevelId(Page<OrganisationUnitHierarchy> organisationUnitHierarchies);

    PageDTO getPageQueryOrganization(Pageable pageable);
}
