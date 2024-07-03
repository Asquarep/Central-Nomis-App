package org.nomis.central.mapper;

import lombok.*;
import org.nomis.central.dto.*;
import org.nomis.central.entity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@Setter
public class ApiMapper {

    public static OrganizationResponse mapToResponse(Organization organization) {
        OrganizationResponse response = new OrganizationResponse();
        response.setName(organization.getName());
        response.setDescription(organization.getDescription());
        response.setType(organization.getType());
        response.setOrganizationUuid(organization.getOrganizationUuid());

        List<SubOrganizationResponse> subOrganizationResponses = getSubOrganizationResponses(organization);
        response.setSubOrganizations(subOrganizationResponses);

        return response;
    }

    private static List<SubOrganizationResponse> getSubOrganizationResponses(Organization organization) {
        List<SubOrganizationResponse> subOrganizationResponses = new ArrayList<>();
        for (SubOrganization subOrg : organization.getSubOrganizations()) {
            SubOrganizationResponse subOrgResponse = new SubOrganizationResponse();
            subOrgResponse.setName(subOrg.getName());
            subOrgResponse.setDescription(subOrg.getDescription());
            subOrgResponse.setSubOrganizationUuid(subOrg.getSubOrganizationUuid());
            subOrgResponse.setType(subOrg.getType());
            subOrganizationResponses.add(subOrgResponse);
        }
        return subOrganizationResponses;
    }


    public static PermissionResponse mapPermissionToResponse(Permission permission) {
        PermissionResponse response = new PermissionResponse();
        response.setName(permission.getName());
        response.setPermissionUuid(permission.getPermissionUuid());
        response.setDescription(permission.getDescription());
        return response;
    }


    public static RoleResponse mapRoleToResponse(Role role) {
        RoleResponse response = new RoleResponse();
        response.setName(role.getName());
        response.setDescription(role.getDescription());
        response.setRoleUuid(role.getRoleUuid());

        Set<PermissionResponse> permissionResponses = role.getPermissions().stream()
                .map(ApiMapper::mapPermissionToResponse)
                .collect(Collectors.toSet());

        response.setPermissions(permissionResponses);

        return response;
    }



    public static UserResponse mapUserToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setUserUuid(user.getUserUuid());

                // Map roles using inline lambda expression
        List<RoleResponse> roleResponses = user.getRoles().stream()
                .map(role -> {
                    RoleResponse roleResponse = new RoleResponse();
                    roleResponse.setName(role.getName());
                    return roleResponse;
                })
                .collect(Collectors.toList());
        response.setRoles(roleResponses);


        // Map permissions
        List<PermissionResponse> permissionResponses = user.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .distinct()
                .map(ApiMapper::mapPermissionToResponse)
                .collect(Collectors.toList());
        response.setPermissions(permissionResponses);

        // Map organization directly within the UserResponse mapper
        response.setOrganization(mapToResponse(user.getOrganization()));

        return response;
    }



    // Map roles
//        List<RoleResponse> roleResponses = user.getRoles().stream()
//                .map(ApiMapper::mapRoleToResponse)
//                .collect(Collectors.toList());
//        response.setRoles(roleResponses);


}
