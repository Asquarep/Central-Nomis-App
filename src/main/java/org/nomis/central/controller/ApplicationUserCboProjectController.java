package org.nomis.central.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.ApplicationUserCboProjectDTO;
import org.nomis.central.domain.entity.ApplicationUserCboProject;
import org.nomis.central.service.ApplicationUserCboProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/api/v1/application-user-cbo-project")
@Slf4j
@RequiredArgsConstructor
public class ApplicationUserCboProjectController {
    private final ApplicationUserCboProjectService applicationUserCboProjectService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
//    @PreAuthorize("hasAnyAuthority('codeset_write', 'admin_write', 'all_permission')")
    public ResponseEntity<List<ApplicationUserCboProject>> save(@RequestBody @Valid ApplicationUserCboProjectDTO applicationUserCboProjectDTO) {
        return ResponseEntity.ok(applicationUserCboProjectService.save(applicationUserCboProjectDTO));
    }

}
