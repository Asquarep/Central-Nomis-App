package org.nomis.central.service;

import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.PermissionRequest;
import org.springframework.data.domain.Pageable;

public interface PermissionService {

    ApiResponse createPermission(PermissionRequest permissionRequest);
    ApiResponse updatePermission(String code,PermissionRequest permissionRequest);
    ApiResponse deletePermission(String code);
    ApiResponse getAllPermissions();
    ApiResponse findByCode(String code);
    PageDTO getPageQueryPermission(Pageable pageable);
}
