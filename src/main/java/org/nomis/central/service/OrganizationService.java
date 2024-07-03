package org.nomis.central.service;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.OrganizationRequest;


public interface OrganizationService {

    ApiResponse createOrganization(OrganizationRequest request);
}
