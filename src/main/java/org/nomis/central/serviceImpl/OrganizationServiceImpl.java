package org.nomis.central.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.OrganizationRequest;
import org.nomis.central.entity.Organization;
import org.nomis.central.entity.SubOrganization;
import org.nomis.central.exception.OrganizationAlreadyExistException;
import org.nomis.central.repository.OrganizationRepository;
import org.nomis.central.repository.SubOrganizationRepository;
import org.nomis.central.service.OrganizationService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final SubOrganizationRepository subOrganizationRepository;

    private final OrganizationRepository organizationRepository;


    @Override
    public Organization createOrganization(OrganizationRequest request) {

        // Check if the organization already exists
        if (organizationRepository.findByName(request.getName()).isPresent()) {
            throw new OrganizationAlreadyExistException("Organization already exists");
        }

        // Create a new organization
        Organization organization = new Organization();
        organization.setName(request.getName());
        organization.setDescription(request.getDescription());
        organization.setType(request.getType());

        // Save the organization in the database
        Organization savedOrganization = organizationRepository.save(organization);

        // For each sub-organization in the request, create a new sub-organization and save it in the database
        for (String subOrganizationName : request.getSubOrganizationNames()) {
            SubOrganization subOrganization = new SubOrganization();
            subOrganization.setName(subOrganizationName);
            subOrganization.setOrganization(savedOrganization);

            // Save the sub-organization in the database
            subOrganizationRepository.save(subOrganization);
        }

        return savedOrganization;

    }
}
