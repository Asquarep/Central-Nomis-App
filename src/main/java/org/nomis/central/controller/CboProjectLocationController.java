package org.nomis.central.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CboProjectLocationDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.CboProjectLocation;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.service.CboProjectLocationService;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/api/v1/cbo-project-location")
@Slf4j
@RequiredArgsConstructor
public class CboProjectLocationController {
    private final CboProjectLocationService cboProjectLocationService;

    @GetMapping
//    @PreAuthorize("hasAnyAuthority('cbo_project_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<OrganisationUnit>> getOrganisationUnitByCboProjectId() {
        return ResponseEntity.ok(cboProjectLocationService.getOrganisationUnitByCboProjectId());
    }

    @GetMapping("/state")
//    @PreAuthorize("hasAnyAuthority('cbo_project_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<OrganisationUnit>> getState() {
        return ResponseEntity.ok(cboProjectLocationService.getState());
    }

    @GetMapping("/state/{stateId}/lga")
//    @PreAuthorize("hasAnyAuthority('cbo_project_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<OrganisationUnit>> getLga(@PathVariable Long stateId) {
        return ResponseEntity.ok(cboProjectLocationService.getLga(stateId));
    }

    @PutMapping
//    @PreAuthorize("hasAnyAuthority('cbo_project_write', 'admin_write', 'all_permission')")
    public ResponseEntity<List<CboProjectLocation>> update(@Valid @RequestBody List<CboProjectLocationDTO> cboProjectLocationDTOS) {
        return ResponseEntity.ok(cboProjectLocationService.updateCboProjectLocation(cboProjectLocationDTOS));
    }


    @GetMapping( "/page-query")
    public ResponseEntity<PageDTO> pageQueryCboProjectLocation(Pageable pageable) {
        return ResponseEntity.ok(cboProjectLocationService.pageQueryCboProjectLocation(pageable));
    }

}
