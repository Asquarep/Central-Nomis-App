package org.nomis.central.service;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.PermissionRequest;

public interface PermissionService {

    ApiResponse createPermission(PermissionRequest permissionRequest);

    ApiResponse updatePermission(String permissionUuid,PermissionRequest permissionRequest);
    ApiResponse deletePermission(String permissionUuid);
    ApiResponse getAllPermissions();
    ApiResponse findByPermissionUuid(String permissionUuid);
}
