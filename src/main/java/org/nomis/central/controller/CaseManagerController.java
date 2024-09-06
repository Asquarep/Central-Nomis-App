package org.nomis.central.controller;

import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.dto.CaseManagerDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.CaseManager;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.CaseManagerRepository;
import org.nomis.central.service.CaseManagerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/community-workers")
@RequiredArgsConstructor
public class CaseManagerController {
    private final CaseManagerService service;

    @PostMapping
    public ResponseEntity<CaseManagerDTO> save(@RequestBody CaseManagerDTO caseManagerDTO) throws URISyntaxException {
        CaseManager caseManager = CaseManager.fromDto(caseManagerDTO);
        CaseManagerDTO dto = CaseManagerDTO.fromEntity(service.save(caseManager));

        return ResponseEntity
                .created(new URI("/api/community-workers/" + dto.getId()))
                .body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CaseManagerDTO> findById(@PathVariable("id") Long id) {
        CaseManager caseManager = service.findById(id).orElseThrow(() -> new EntityNotFoundException("CaseManager  not found"));

        return  ResponseEntity.ok(CaseManagerDTO.fromEntity(caseManager));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        service.deleteById(id);
    }

    @GetMapping
    public ResponseEntity<List<CaseManager>> list(@RequestParam(required = false, defaultValue = "*") String search, @PageableDefault(100) Pageable pageable) {
        Page<CaseManager> page = service.findAll(search, pageable);
        HttpHeaders headers = new HttpHeaders();
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    CaseManagerRepository caseManagerRepository;
    @GetMapping("/designation/{designation}")
    public ResponseEntity<List<CaseManager>> assessorList(@PathVariable("designation") String designation, String search, @PageableDefault(100) Pageable pageable) {
        Page<CaseManager>  page;
        if(designation.equalsIgnoreCase("assessor")
                ||designation.equalsIgnoreCase("case_manager")
                ||designation.equalsIgnoreCase("volunteer")
                ||designation.equalsIgnoreCase("case_worker")) {
            page = service.findByAnyOfTheDesignations(pageable);
        }
        else
            page = service.findByDesignation(designation, pageable);

//        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        HttpHeaders headers = new HttpHeaders();
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/page-query")
//    @PreAuthorize("hasAnyAuthority('case_manager_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<Page<CaseManagerDTO>> pageQuery(@RequestParam(required = false, defaultValue = "*") String search, @PageableDefault(100) Pageable pageable) {
        Page<CaseManager> page = service.findAll(search, pageable);
        List<CaseManagerDTO> dtoList = page
                .stream()
                .map(CaseManagerDTO::fromEntity).collect(Collectors.toList());

        return ResponseEntity.ok(new PageImpl<>(dtoList, pageable, page.getTotalElements()));
    }

    @GetMapping("/{caseManagerId}/others")
//    @PreAuthorize("hasAnyAuthority('case_manager_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<CaseManagerDTO>> findByCaseManagerIdNot(@PathVariable Long caseManagerId) {

        return ResponseEntity.ok(service.findByCaseManagerIdNot(caseManagerId).stream()
                .map(CaseManagerDTO::fromEntity).collect(Collectors.toList())
        );
    }

    @GetMapping("/{caseManagerId}/page-others")
//    @PreAuthorize("hasAnyAuthority('case_manager_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<Page<CaseManagerDTO>> pageFindByCaseManagerIdNot(@PathVariable Long caseManagerId, Pageable pageable) {
        Page<CaseManager> page = service.findByCaseManagerIdNot(caseManagerId, pageable);
        List<CaseManagerDTO> dtoList = page
                .stream()
                .map(CaseManagerDTO::fromEntity).collect(Collectors.toList());

        return ResponseEntity.ok(new PageImpl<>(dtoList, pageable, page.getTotalElements()));
    }

    @PutMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('case_manager_write', 'admin_write', 'all_permission')")
    public ResponseEntity<CaseManagerDTO> update(@RequestBody CaseManagerDTO caseManagerDTO, @PathVariable("id") Long id) {
        CaseManager caseManager = CaseManager.fromDto(caseManagerDTO);

        return ResponseEntity.ok(CaseManagerDTO.fromEntity(service.update(caseManager, id)));
    }


    @GetMapping( "/page-query/case-manager")
    public ResponseEntity<PageDTO> pageQueryCaseManager(Pageable pageable) {
        return ResponseEntity.ok(service.pageQueryCaseManager(pageable));
    }



}
