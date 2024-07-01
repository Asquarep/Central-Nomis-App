package org.nomis.central.service;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RoleRequest;
import org.nomis.central.entity.Role;

public interface RoleService {

    ApiResponse createRole(RoleRequest roleRequest);
}
