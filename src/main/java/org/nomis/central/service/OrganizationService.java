package org.nomis.central.service;

import org.nomis.central.dto.OrganizationRequest;
import org.nomis.central.entity.Organization;

public interface OrganizationService {

    Organization createOrganization(OrganizationRequest request);
}
