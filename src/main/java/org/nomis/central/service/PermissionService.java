package org.nomis.central.service;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.PermissionRequest;

public interface PermissionService {

    ApiResponse createPermission(PermissionRequest permissionRequest);
}
