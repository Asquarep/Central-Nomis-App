package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.domain.entity.OrganisationUnitHierarchy;
import org.nomis.central.domain.entity.School;
import org.nomis.central.domain.mapper.ApiMapper;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.OrganisationUnitHierarchyRepository;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.nomis.central.service.OrganizationService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@Slf4j
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {
    private static final Long WARD_LEVEL = 4L;
    private final OrganisationUnitRepository organisationUnitRepository;
    private final OrganisationUnitHierarchyRepository organisationUnitHierarchyRepository;
    private final int UN_ARCHIVED = 0;



    @Override
    public ApiResponse createOrganization(OrganizationRequest request) {
        return null;
    }

    public ApiResponse getAllOrganizations(){
        List<OrganizationResponse> list = organisationUnitRepository.findAll().stream().map(ApiMapper::mapOrganizationToResponse)
                .toList();
        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Fetched Successfully")
                .data(list).build();
    }

    @Override
    public Page<OrganisationUnitHierarchy> getOrganisationUnitHierarchies(Long parent_org_unit_id, Long org_unit_level_id, Pageable pageable) {
        return organisationUnitHierarchyRepository.findAllByParentOrganisationUnitIdAndOrganisationUnitLevelId(parent_org_unit_id, org_unit_level_id, pageable);
    }

    @Override
    public List<OrganizationResponse> getOrganisationUnitSubsetByParentOrganisationUnitIdAndOrganisationUnitLevelId(Page<OrganisationUnitHierarchy> organisationUnitHierarchies) {
        List<OrganizationResponse> organisationUnitDTOS = new ArrayList<>();
        organisationUnitHierarchies.forEach(organisationUnitHierarchy -> {
            OrganisationUnit organisationUnit = organisationUnitHierarchy.getOrganisationUnitByOrganisationUnitId();
            Long orgUnitId = organisationUnit.getParentOrganisationUnitId();
            organisationUnitDTOS.add(OrganizationResponse.fromEntity(findOrganisationUnits(organisationUnit, orgUnitId)));
        });

        return organisationUnitDTOS;
    }


    private OrganisationUnit findOrganisationUnits(OrganisationUnit organisationUnit, Long orgUnitId) {
        for (int i = 0; i < 2; i++) {
            Optional<OrganisationUnit> optionalOrganisationUnit = organisationUnitRepository.findByIdAndArchived(orgUnitId, UN_ARCHIVED);
            if (optionalOrganisationUnit.isPresent()) {
                if (organisationUnit.getParentOrganisationUnitName() == null) {
                    organisationUnit.setParentOrganisationUnitName(optionalOrganisationUnit.get().getName());
                } else if (organisationUnit.getParentParentOrganisationUnitName() == null) {
                    organisationUnit.setParentParentOrganisationUnitName(optionalOrganisationUnit.get().getName());
                }
                orgUnitId = optionalOrganisationUnit.get().getParentOrganisationUnitId();
            }
        }
        return organisationUnit;
    }



    @Override
    public PageDTO getPageQueryOrganization(Pageable pageable) {
        Page<OrganisationUnit> allOrganisationUnit = findAllOrganisations(pageable);
        return PaginationUtil.generatePagination(allOrganisationUnit, getSchoolFromPage(allOrganisationUnit));
    }

    private Page<OrganisationUnit> findAllOrganisations(Pageable pageable) {

        Page<OrganisationUnit> organisationUnits = organisationUnitRepository.findAll(pageable);
        if (organisationUnits.isEmpty()) {
            throw new EntityNotFoundException("No school found");
        }
        return organisationUnits;
    }

    public List<OrganizationResponse> getSchoolFromPage(Page<OrganisationUnit> page) {
        return page.getContent().stream()
                .map(this::mapOrganizationResponse)
                .collect(Collectors.toList());
    }


    private OrganizationResponse mapOrganizationResponse(OrganisationUnit organisationUnit) {
        OrganizationResponse organizationResponse = new OrganizationResponse();
        organizationResponse.setOrganizationUuid(organisationUnit.getOrganizationUuid());
        organizationResponse.setName(organisationUnit.getName());
        BeanUtils.copyProperties(organisationUnit, organizationResponse);
        return organizationResponse;
    }

}