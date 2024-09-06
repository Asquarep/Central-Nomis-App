package org.nomis.central.service;

import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.RoleRequest;
import org.springframework.data.domain.Pageable;

public interface RoleService {

    ApiResponse createRole(RoleRequest roleRequest);
    ApiResponse updateRole(String userUuid, RoleRequest roleRequest);
    ApiResponse getRoleByCode(String code);
    ApiResponse getAllRoles();
    ApiResponse deleteRole(String roleName);

    PageDTO getPageQueryRoles(Pageable pageable);

}
