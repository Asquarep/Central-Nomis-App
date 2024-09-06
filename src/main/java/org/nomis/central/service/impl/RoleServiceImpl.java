package org.nomis.central.service.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.Menu;
import org.nomis.central.domain.entity.Permission;
import org.nomis.central.domain.entity.Role;
import org.nomis.central.domain.entity.User;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.domain.mapper.ApiMapper;
import org.nomis.central.repository.MenuRepository;
import org.nomis.central.repository.PermissionRepository;
import org.nomis.central.repository.RoleRepository;
import org.nomis.central.repository.UserRepository;
import org.nomis.central.service.RoleService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.nomis.central.service.impl.ImplementerServiceImpl.UN_ARCHIVED;


@Service
@Slf4j
@AllArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private Set<Permission> permissions;
    private final ApiMapper apiMapper;
    private final MenuRepository menuRepository;

    @Override
    public ApiResponse createRole(RoleRequest roleRequest) {

        if (roleRepository.findByName(roleRequest.getName()).isPresent()) {
            throw new EntityAlreadyExistException("Role with name " + roleRequest.getName() + " already exists");
        }

        validatePermissions(roleRequest);
        // Fetch menus with current persistence context
        Set<Menu> menus = assignMenuRole(roleRequest.getMenuIds());

        Role role = new Role();
        role.setName(roleRequest.getName());
        role.setCode(roleRequest.getName().replace(" ", "_"));
        role.setDescription(roleRequest.getDescription());
        role.setPermissions(permissions);
        role.setMenu(menus);
        role.setArchived(UN_ARCHIVED);


        Role savedRole = roleRepository.save(role);
        log.info("Role Saved: {}", savedRole);


        RoleResponse roleResponse = apiMapper.mapRoleToResponse(savedRole);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Role Created Successfully")
                .data(roleResponse)
                .build();

    }


    @NotNull
    private Set<Menu> assignMenuRole(List<Long>menuId) {
        Set<Menu> menus = menuId.stream()
                .map(id -> menuRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Error: menus code is not found:" + id)))
                .collect(Collectors.toSet());
        log.info("menus found: {}", menus);
        return menus;
    }


    @Override
    public ApiResponse updateRole(String code, RoleRequest roleRequest) {

        Role role = roleRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException("Role with name " + code + " not found"));

//        Role role = roleRepository.findByName(roleRequest.getName())
//                .orElseThrow(() -> new EntityNotFoundException("Role with name " + roleRequest.getName() + " not found"));

        log.info("Role Found: {}", role);

        log.info("Role Request: {}", roleRequest);

        validatePermissions(roleRequest);

        Set<Menu> menus = assignMenuRole(roleRequest.getMenuIds());

        role.setName(roleRequest.getName());
        role.setDescription(roleRequest.getDescription());
        role.setPermissions(permissions);
        role.setMenu(menus);

        Role updatedRole = roleRepository.save(role);
        log.info("Role Updated: {}", updatedRole);


        RoleResponse roleResponse = apiMapper.mapRoleToResponse(updatedRole);
        log.info("Role Updated: {}", roleResponse);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Role Updated Successfully")
                .data(roleResponse)
                .build();

    }

    private Set<Permission> validatePermissions(RoleRequest roleRequest) {
        for (String code : roleRequest.getPermissions()) {
            Permission permission = permissionRepository.findByCode(code)
                    .orElseThrow(() -> new EntityNotFoundException("Permission with code " + code + " not found"));
            permissions.add(permission);
        }
        return permissions;
    }


    @Override
    public ApiResponse deleteRole(String code) {

        // Find the role by its name
        Role role = roleRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException("Role with name " + code + " not found"));

        // Remove role from any users that have it
        for (User user : role.getUser()) {
            user.getRoles().remove(role);
            userRepository.save(user);
        }

        // Remove role from any permissions that have it (if there are any such mappings)
        for (Permission permission : role.getPermissions()) {
            permission.getRoles().remove(role);
            permissionRepository.save(permission);
        }

        // Delete the role from the repository
        roleRepository.delete(role);
        log.info("Role Deleted: {}", role);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Role Deleted Successfully")
                .build();
    }



    @Override
    public ApiResponse getRoleByCode(String code) {

        Role role = roleRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException("Role with uuid " + code + " not found"));

        RoleResponse roleResponse = apiMapper.mapRoleToResponse(role);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Role Retrieved Successfully")
                .data(roleResponse)
                .build();

    }

    @Override
    public ApiResponse getAllRoles(){

        List<Role> roles = roleRepository.findAll();
        log.info("Roles Found: {}", roles);

        if (roles.isEmpty()){
            return ApiResponse.builder()
                    .statusCode(String.valueOf(HttpStatus.OK.value()))
                    .message("Roles Retrieved Successfully")
                    .data(roles)
                    .build();
        }

        List<RoleResponse> roleResponses = roles.stream()
                .map(apiMapper::mapRoleToResponse)
                .collect(Collectors.toList());

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Roles Retrieved Successfully")
                .data(roleResponses)
                .build();
    }

    @Override
    public PageDTO getPageQueryRoles(Pageable pageable) {
        Page<Role> rolePage = findAllRoles(pageable);
        return PaginationUtil.generatePagination(rolePage, getRoleFromPage(rolePage));
    }

    private Page<Role> findAllRoles(Pageable pageable) {
        Page<Role> rolePage = roleRepository.findAll(pageable);
        if (rolePage.isEmpty()) {
            throw new EntityNotFoundException("No roles found");
        }
        return rolePage;
    }

    public List<RoleResponse> getRoleFromPage(Page<Role> page) {
        return page.getContent().stream()
                .map(apiMapper::mapRoleToResponse)
                .collect(Collectors.toList());
    }


}

