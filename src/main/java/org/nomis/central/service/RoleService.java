package org.nomis.central.service;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RoleRequest;
import org.nomis.central.entity.Role;

public interface RoleService {

    ApiResponse createRole(RoleRequest roleRequest);
    ApiResponse updateRole(RoleRequest roleRequest);
    ApiResponse getRoleByUuid(String roleUuid);
    ApiResponse getAllRoles();
}
