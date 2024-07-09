package org.nomis.central.service;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RoleRequest;

public interface RoleService {

    ApiResponse createRole(RoleRequest roleRequest);
    ApiResponse updateRole(String userUuid, RoleRequest roleRequest);
    ApiResponse getRoleByUuid(String roleUuid);
    ApiResponse getAllRoles();
    ApiResponse deleteRole(String roleName);
}
