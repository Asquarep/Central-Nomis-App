package org.nomis.central.serviceImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.OrganizationRequest;
import org.nomis.central.dto.OrganizationResponse;
import org.nomis.central.entity.Organization;
import org.nomis.central.entity.SubOrganization;
import org.nomis.central.exception.OrganizationAlreadyExistException;
import org.nomis.central.repository.OrganizationRepository;
import org.nomis.central.repository.SubOrganizationRepository;
import org.nomis.central.service.OrganizationService;
import org.nomis.central.utils.UUIDGenerator;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.nomis.central.mapper.ApiMapper.mapToResponse;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final SubOrganizationRepository subOrganizationRepository;

    private final OrganizationRepository organizationRepository;



    @Override
    public ApiResponse createOrganization(OrganizationRequest request) {

        Optional<Organization> savedOrganization = organizationRepository.findByName(request.getName());
        log.info("Organization found: {}", savedOrganization);

        // Check if the organization already exists
        if (savedOrganization.isPresent()) {
            throw new OrganizationAlreadyExistException("Organization already exists");
        }

        String subOrganizationUuid = UUIDGenerator.generateRandomUUID();


        // Create a new organization
        Organization organization = new Organization();
        organization.setName(request.getName());
        organization.setOrganizationUuid(subOrganizationUuid);
        organization.setDescription(request.getDescription());
        organization.setType(request.getType());



        List<SubOrganization>subOrganizations = new ArrayList<>();

        // For each sub-organization in the request, create a new sub-organization and save it in the database
        for (SubOrganization subOrganizationName : request.getSubOrganizations()) {

            SubOrganization subOrganization = new SubOrganization();

            subOrganization.setSubOrganizationUuid(subOrganizationUuid);
            subOrganization.setName(subOrganizationName.getName());
            subOrganization.setDescription(subOrganizationName.getDescription());
            subOrganization.setType(subOrganizationName.getType());
            //subOrganization.setOrganization(subOrganization.getOrganization());

            subOrganizations.add(subOrganization);

        }

        organization.setSubOrganizations(subOrganizations);


           organizationRepository.save(organization);
           subOrganizationRepository.saveAll(subOrganizations);

        OrganizationResponse organizationResponse = mapToResponse(organization);

        return ApiResponse.builder()
                     .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                     .message("Organization Created Successfully")
                     .data(organizationResponse)
                     .build();


    }


}