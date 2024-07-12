package org.nomis.central.service;

import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.OrganizationRequest;


public interface OrganizationService {

    ApiResponse createOrganization(OrganizationRequest request);
}
