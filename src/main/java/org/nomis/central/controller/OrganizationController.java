package org.nomis.central.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.OrganizationRequest;
import org.nomis.central.serviceImpl.OrganizationServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrganizationController {

    private final OrganizationServiceImpl organizationService;

    //Versioning through URI Path
    private static final String BASE_VERSION = "/api/v1/organizations";

    @PostMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> createOrganization(@RequestBody @Valid OrganizationRequest request) {
        return ResponseEntity.ok(organizationService.createOrganization(request));
    }

    @GetMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> getOrganizations() {
        return ResponseEntity.ok(organizationService.getAllOrganizations());
    }
}
