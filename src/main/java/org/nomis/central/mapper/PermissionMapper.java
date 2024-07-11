package org.nomis.central.mapper;

import org.mapstruct.Mapper;
import org.nomis.central.dto.PermissionRequest;
import org.nomis.central.dto.PermissionResponse;
import org.nomis.central.dto.UserResponse;
import org.nomis.central.entity.Permission;
import org.nomis.central.entity.User;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    PermissionResponse permissionToPermissionResponse(Permission permission);

    Permission permissionResponseToPermission(PermissionResponse response);

    PermissionRequest permissionToPermissionRequest(Permission permission);

    Permission permissionRequestToPermission(PermissionRequest request);

}
