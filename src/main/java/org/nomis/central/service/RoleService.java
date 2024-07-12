package org.nomis.central.service;

import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.RoleRequest;

public interface RoleService {

    ApiResponse createRole(RoleRequest roleRequest);
    ApiResponse updateRole(String userUuid, RoleRequest roleRequest);
    ApiResponse getRoleByCode(String code);
    ApiResponse getAllRoles();
    ApiResponse deleteRole(String roleName);
}
