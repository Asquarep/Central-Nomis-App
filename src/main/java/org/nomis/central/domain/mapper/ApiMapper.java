package org.nomis.central.domain.mapper;

import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.ApplicationUserCboProject;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.domain.entity.Permission;
import org.nomis.central.domain.entity.Role;
import org.nomis.central.domain.entity.User;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.ApplicationUserCboProjectRepository;
import org.nomis.central.repository.ApplicationUserOrganisationUnitRepository;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.nomis.central.utils.Constants.UN_ARCHIVED;


@RequiredArgsConstructor
@Slf4j
@Component
public class ApiMapper {
    private final OrganisationUnitRepository organisationUnitRepository;
    private final ApplicationUserOrganisationUnitRepository applicationUserOrganisationUnitRepository;
    private final ApplicationUserCboProjectRepository applicationUserCboProjectRepository;
//    private final PermissionMapper permissionMapper;


    public static OrganizationResponse mapOrganizationToResponse(OrganisationUnit organization) {
        OrganizationResponse response = new OrganizationResponse();
        response.setId(organization.getId());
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
                .map(PermissionResponse::fromEntity)
                .collect(Collectors.toSet());

        Set<MenuResponse> menus = role.getMenu().stream()
                .map(MenuResponse::fromEntity)
                .collect(Collectors.toSet());


        response.setPermissions(permissionResponses);
        response.setMenus(menus);

        return response;
    }



    public static String mapSimplePermissionToResponse(Permission permission) {
        return permission.getCode();

    }


    public static SimplifiedOrganizationResponse mapOrganizationToSimplifiedResponse(OrganisationUnit organization) {
        SimplifiedOrganizationResponse response = new SimplifiedOrganizationResponse();
        response.setName(organization.getName());
        response.setDescription(organization.getDescription());
        response.setOrganizationUuid(organization.getOrganizationUuid());
        return response;
    }


    public UserResponse mapUserToResponse(User user) {

        UserResponse response = new UserResponse();
        response.setUsername(user.getUserName());

        BeanUtils.copyProperties(user, response);

        response.setUserUuid(user.getUserUuid());

        // Map roles using inline lambda expression
        List<String> roleResponses = user.getRoles().stream()
                .map(Role::getCode)
                .collect(Collectors.toList());
        response.setRoles(roleResponses);

        // Map permissions
        List<String> permissionResponses = user.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .distinct()
                .map(ApiMapper::mapSimplePermissionToResponse)
                .collect(Collectors.toList());
        response.setPermissions(permissionResponses);

        // Map cboProjects ids
        List<Long> cboProjectIds = user.getApplicationUserCboProjectsById()
//                .findAllByApplicationUserIdAndArchivedOrderByIdAsc(user.getId(), UN_ARCHIVED).stream()
                .stream()
                        .map(ApplicationUserCboProject::getCboProjectId).distinct()
                                .collect(Collectors.toList());
        response.setCboProjectIds(cboProjectIds);

        return response;
    }


}
