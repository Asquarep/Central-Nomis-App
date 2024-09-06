package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.RoleRequest;
import org.nomis.central.service.impl.RoleServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class RoleController {
    private final RoleServiceImpl roleService;
    //Versioning through URI Path
    private static final String BASE_VERSION = "/api/v1/roles";

    @PostMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> createRole(@RequestBody @Valid RoleRequest roleRequest) {
        ApiResponse apiResponse = roleService.createRole(roleRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @PutMapping(BASE_VERSION +  "/{code}")
    public ResponseEntity<ApiResponse> updateRole(@RequestBody @Valid RoleRequest roleRequest,
                                                  @PathVariable String code) {
        ApiResponse apiResponse = roleService.updateRole(code, roleRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @GetMapping(BASE_VERSION + "/{code}")
    public ResponseEntity<ApiResponse> getRoleByRoleUuid(@PathVariable String code) {
        ApiResponse apiResponse = roleService.getRoleByCode(code);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> getAllRole( ) {
        ApiResponse apiResponse = roleService.getAllRoles();
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping(BASE_VERSION + "/{code}")
    public ResponseEntity<ApiResponse> deleteRole(@PathVariable String code) {
        ApiResponse apiResponse = roleService.deleteRole(code);
        return ResponseEntity.ok(apiResponse);
    }


    @GetMapping(BASE_VERSION + "/page-query")
    public ResponseEntity<PageDTO> pageQueryRoles(Pageable pageable) {
        return ResponseEntity.ok(roleService.getPageQueryRoles(pageable));
    }

}
