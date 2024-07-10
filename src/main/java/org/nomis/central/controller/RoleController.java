package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RoleRequest;
import org.nomis.central.service.serviceImpl.RoleServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RoleController {
    private final RoleServiceImpl roleService;
    //Versioning through URI Path
    private static final String BASE_VERSION = "/api/v1/roles";

    @PostMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> createPermission(@RequestBody @Valid RoleRequest roleRequest) {
        ApiResponse apiResponse = roleService.createRole(roleRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @PutMapping(BASE_VERSION +  "/{roleUuid}")
    public ResponseEntity<ApiResponse> updateRole(@RequestBody @Valid RoleRequest roleRequest,
                                                  @PathVariable String roleUuid) {
        ApiResponse apiResponse = roleService.updateRole(roleUuid, roleRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @GetMapping(BASE_VERSION + "/{roleUuid}")
    public ResponseEntity<ApiResponse> getRoleByRoleUuid(@PathVariable("roleUuid") String roleUuid) {
        ApiResponse apiResponse = roleService.getRoleByUuid(roleUuid);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> getAllRole( ) {
        ApiResponse apiResponse = roleService.getAllRoles();
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping(BASE_VERSION + "/{roleUuid}")
    public ResponseEntity<ApiResponse> deleteRole(@PathVariable("roleUuid") String roleUuid) {
        ApiResponse apiResponse = roleService.deleteRole(roleUuid);
        return ResponseEntity.ok(apiResponse);
    }

}
