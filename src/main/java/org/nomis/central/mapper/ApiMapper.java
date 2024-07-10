package org.nomis.central.mapper;

import lombok.*;
import org.nomis.central.dto.*;
import org.nomis.central.entity.*;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@Setter
@RequiredArgsConstructor
public class ApiMapper {
    private final OrganisationUnitRepository organisationUnitRepository;

    public static OrganizationResponse mapOrganizationToResponse(OrganisationUnit organization) {
        OrganizationResponse response = new OrganizationResponse();
        response.setName(organization.getName());
        response.setDescription(organization.getDescription());
        //response.setType(organization.getType());
        response.setOrganizationUuid(organization.getOrganizationUuid());

        //List<SubOrganizationResponse> subOrganizationResponses = getSubOrganizationResponses(organization);
        //response.setSubOrganizations(subOrganizationResponses);

        return response;
    }

//    private static List<SubOrganizationResponse> getSubOrganizationResponses(Organization organization) {
//        List<SubOrganizationResponse> subOrganizationResponses = new ArrayList<>();
//        for (SubOrganization subOrg : organization.getSubOrganizations()) {
//            SubOrganizationResponse subOrgResponse = new SubOrganizationResponse();
//            BeanUtils.copyProperties(subOrg, subOrgResponse);
//            /*subOrgResponse.setName(subOrg.getName());
//            subOrgResponse.setDescription(subOrg.getDescription());
//            subOrgResponse.setSubOrganizationUuid(subOrg.getSubOrganizationUuid());
//            subOrgResponse.setType(subOrg.getType());*/
//            subOrganizationResponses.add(subOrgResponse);
//        }
//        return subOrganizationResponses;
//    }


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



    public static String mapSimplePermissionToResponse(Permission permission) {
        return permission.getName();

    }


    public static SimplifiedOrganizationResponse mapOrganizationToSimplifiedResponse(OrganisationUnit organization) {
        SimplifiedOrganizationResponse response = new SimplifiedOrganizationResponse();
        response.setName(organization.getName());
        response.setDescription(organization.getDescription());
        //response.setType(organization.getType());
        response.setOrganizationUuid(organization.getOrganizationUuid());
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
        response.setEnabled(user.isEnabled());
        response.setCurrentOrganisationUnitId(user.getCurrentOrganisationUnitId());


        // Map roles using inline lambda expression
        List<String> roleResponses = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toList());
        response.setRoles(roleResponses);

        // Map permissions
        List<String> permissionResponses = user.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .distinct()
                .map(ApiMapper::mapSimplePermissionToResponse)
                .collect(Collectors.toList());
        response.setPermissions(permissionResponses);


        // Map organization directly within the UserResponse mapper
        //response.setOrganization(mapOrganizationToSimplifiedResponse(user.getOrganization()));

        return response;
    }


}
