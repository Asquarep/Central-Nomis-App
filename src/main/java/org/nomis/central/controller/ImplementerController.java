package org.nomis.central.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.ImplementerDTO;
import org.nomis.central.domain.entity.Implementer;
import org.nomis.central.service.ImplementerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/api/v1/implementers")
@Slf4j
@RequiredArgsConstructor
public class ImplementerController {
    private final ImplementerService implementerService;


    @GetMapping
//     @PreAuthorize("hasAnyAuthority('implementer_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<ImplementerDTO>> getAllImplementers() {
        return ResponseEntity.ok(implementerService.getAllImplementers());
    }

    @GetMapping("/{id}")
//     @PreAuthorize("hasAnyAuthority('implementer_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<ImplementerDTO> getImplementer(@PathVariable Long id) {
        return ResponseEntity.ok(implementerService.getImplementer(id));
    }

    @PostMapping
//    @PreAuthorize("hasAnyAuthority('implementer_write', 'admin_write', 'all_permission')")
    public ResponseEntity<ImplementerDTO> saveImplementer(@Valid @RequestBody ImplementerDTO implementerDTO) {
        Implementer implementer = Implementer.fromDto(implementerDTO);
        return ResponseEntity.ok(ImplementerDTO.fromEntity(implementerService.save(implementer)));
    }

    @PutMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('implementer_write', 'admin_write', 'all_permission')")
    public ResponseEntity<ImplementerDTO> updateImplementer(@PathVariable Long id, @Valid @RequestBody ImplementerDTO implementerDTO) {
        ImplementerDTO oldImplementer = implementerService.getImplementer(id);
        implementerDTO.setCode(oldImplementer.getCode());
        implementerDTO.setUid(oldImplementer.getUid());
        return ResponseEntity.ok(implementerService.updateImplementer(id, implementerDTO));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
//    @PreAuthorize("hasAnyAuthority('implementer_delete', 'admin_delete', 'all_permission')")
    public void delete(@PathVariable Long id) {
        implementerService.deleteImplementer(id);
    }

}
