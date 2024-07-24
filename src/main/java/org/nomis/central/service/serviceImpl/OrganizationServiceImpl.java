package org.nomis.central.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.OrganizationRequest;
import org.nomis.central.domain.dto.OrganizationResponse;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.domain.entity.OrganisationUnitHierarchy;
import org.nomis.central.domain.mapper.ApiMapper;
import org.nomis.central.repository.OrganisationUnitHierarchyRepository;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.nomis.central.service.OrganizationService;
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
//        Optional<Organization> savedOrganization = organisationUnitRepository.findByName(request.getName());
//        log.info("Organization found: {}", savedOrganization);
//
//        // Check if the organization already exists
//        if (savedOrganization.isPresent()) {
//            throw new EntityAlreadyExistException("Organization already exists");
//        }
//
//        String subOrganizationUuid = UUIDGenerator.generateRandomUUID();
//
//
//        // Create a new organization
//        Organization organization = new Organization();
//        organization.setName(request.getName());
//        organization.setOrganizationUuid(subOrganizationUuid);
//        organization.setDescription(request.getDescription());
//        organization.setType(request.getType());
//
//
//
//        List<SubOrganization>subOrganizations = new ArrayList<>();
//
//        // For each sub-organization in the request, create a new sub-organization and save it in the database
//        for (SubOrganization subOrganizationName : request.getSubOrganizations()) {
//
//            SubOrganization subOrganization = new SubOrganization();
//
//            subOrganization.setSubOrganizationUuid(subOrganizationUuid);
//            subOrganization.setName(subOrganizationName.getName());
//            subOrganization.setDescription(subOrganizationName.getDescription());
//            subOrganization.setType(subOrganizationName.getType());
//
//
//            subOrganizations.add(subOrganization);
//
//        }
//
//        organization.setSubOrganizations(subOrganizations);
//
//
//           organisationUnitRepository.save(organization);
//           subOrganizationRepository.saveAll(subOrganizations);
//
//        OrganizationResponse organizationResponse = mapOrganizationToResponse(organization);
//
//        return ApiResponse.builder()
//                     .statusCode(String.valueOf(HttpStatus.CREATED.value()))
//                     .message("Organization Created Successfully")
//                     .data(organizationResponse)
//                     .build();
        return null;
    }

    public ApiResponse getAllOrganizations(){
        List<OrganizationResponse> list = organisationUnitRepository.findAll().stream().map(ApiMapper::mapOrganizationToResponse)
                .collect(Collectors.toList());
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
//            if (organisationUnit.getOrganisationUnitLevelId() == WARD_LEVEL) {
//                organisationUnit.setHouseholdMaxCount(householdService.getMaxHouseholdIdByWardId(organisationUnit.getId()));
//            }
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



}