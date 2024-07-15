package org.nomis.central.domain.mapper;

import lombok.*;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.domain.entity.Permission;
import org.nomis.central.domain.entity.Role;
import org.nomis.central.domain.entity.User;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@RequiredArgsConstructor
@Component
public class ApiMapper {
    private final OrganisationUnitRepository organisationUnitRepository;
    private final PermissionMapper permissionMapper;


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


    public RoleResponse mapRoleToResponse(Role role) {
        RoleResponse response = new RoleResponse();
        response.setName(role.getName());
        response.setDescription(role.getDescription());
        response.setCode(role.getCode());

        Set<PermissionResponse> permissionResponses = role.getPermissions().stream()
                .map(permission -> permissionMapper.permissionToPermissionResponse(permission))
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


    public UserResponse mapUserToResponse(User user) {

        UserResponse response = new UserResponse();
        OrganisationUnit organisationUnit = organisationUnitRepository.findById(user.getCurrentOrganisationUnitId())
                .orElseThrow(() -> new EntityNotFoundException("Organisation Unit not found"));

        response.setCurrentOrganisationUnitName(organisationUnit.getName());
        response.setUserUuid(user.getUserUuid());
        BeanUtils.copyProperties(user, response);

        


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

        return response;
    }


}
