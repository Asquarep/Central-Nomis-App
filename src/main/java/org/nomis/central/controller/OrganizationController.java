package org.nomis.central.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.OrganizationRequest;
import org.nomis.central.domain.dto.OrganizationResponse;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.OrganisationUnitHierarchy;
import org.nomis.central.service.impl.OrganizationServiceImpl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrganizationController {

    private final OrganizationServiceImpl organizationService;

    //Versioning through URI Path
    private static final String BASE_VERSION = "/api/v1/organizations";

    @PostMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> createOrganization(@RequestBody @Valid OrganizationRequest request) {
        return ResponseEntity.ok(organizationService.createOrganization(request));
    }

    @GetMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> getOrganizations() {
        return ResponseEntity.ok(organizationService.getAllOrganizations());
    }

    @GetMapping(BASE_VERSION + "/hierarchy/{parentOrgUnitId}/{orgUnitLevelId}")
    //  @PreAuthorize("hasAnyAuthority('organisation_unit_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<OrganizationResponse>> getOrganisationUnitSubsetByParentOrganisationUnitIdAndOrganisationUnitLevelId(@PathVariable Long parentOrgUnitId, @PathVariable Long orgUnitLevelId, @PageableDefault(300) Pageable pageable) {
        Page<OrganisationUnitHierarchy> page = organizationService.getOrganisationUnitHierarchies(parentOrgUnitId, orgUnitLevelId, pageable);
        HttpHeaders headers = new HttpHeaders();

        List<OrganizationResponse> organisationResponseList = organizationService
                .getOrganisationUnitSubsetByParentOrganisationUnitIdAndOrganisationUnitLevelId(page);
        organisationResponseList.sort(Comparator.comparing(OrganizationResponse::getName));

        return new ResponseEntity<>(organisationResponseList, headers, HttpStatus.OK);
    }

    @GetMapping(BASE_VERSION +"/page-query")
    public ResponseEntity<PageDTO> pageQueryOrganisation(Pageable pageable) {
        return ResponseEntity.ok(organizationService.getPageQueryOrganization(pageable));
    }
}
