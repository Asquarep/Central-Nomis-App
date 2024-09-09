package org.nomis.central.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CboDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.Cbo;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.service.CboService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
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
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/cbos")
@Slf4j
@RequiredArgsConstructor
public class CboController {
    private final CboService cboService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
//    @PreAuthorize("hasAnyAuthority('cbo_write', 'admin_write', 'all_permission')")
    public ResponseEntity<CboDTO> save(@RequestBody CboDTO cboDTO) {
        Cbo cbo = Cbo.fromDto(cboDTO);
        return ResponseEntity.ok(CboDTO.fromEntity(cboService.save(cbo)));
    }

    @GetMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('cbo_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<CboDTO> findById(@PathVariable("id") Long id) {
        Cbo cbo = cboService.findById(id).orElseThrow(() -> new EntityNotFoundException("Cbo not found"));
        return  ResponseEntity.ok(CboDTO.fromEntity(cbo));
    }

    @DeleteMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('cbo_write', 'admin_write', 'all_permission')")
    public void delete(@PathVariable("id") Long id) {

        cboService.deleteById(id);
    }

    @GetMapping
//    @PreAuthorize("hasAnyAuthority('cbo_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<CboDTO>> list() {
        return ResponseEntity.ok(cboService.findAll()
                .stream().map(CboDTO::fromEntity).collect(Collectors.toList()));
    }

//    @GetMapping("/page-query")
////    @PreAuthorize("hasAnyAuthority('cbo_read', 'general_read', 'admin_read', 'all_permission')")
//    public ResponseEntity<Page<CboDTO>> pageQuery(Pageable pageable) {
//        Page<Cbo> cboPage = cboService.findAll(pageable);
//        List<CboDTO> dtoList = cboPage
//                .stream()
//                .map(CboDTO::fromEntity).collect(Collectors.toList());
//
//        return ResponseEntity.ok(new PageImpl<>(dtoList, pageable, cboPage.getTotalElements()));
//    }

    @PutMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('cbo_write', 'admin_write', 'all_permission')")
    public ResponseEntity<CboDTO> update(@RequestBody CboDTO cboDTO, @PathVariable("id") Long id) {
        Cbo cbo = Cbo.fromDto(cboDTO);

        return ResponseEntity.ok(CboDTO.fromEntity(cboService.update(cbo, id)));
    }

    @GetMapping("/code/{code}")
//    @PreAuthorize("hasAnyAuthority('cbo_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<Boolean> existByCode(@PathVariable String code) {
        return ResponseEntity.ok(cboService.existByCode(code));
    }


    @GetMapping( "/page-query")
    public ResponseEntity<PageDTO> pageQueryCbo(Pageable pageable) {
        return ResponseEntity.ok(cboService.pageQueryCbo(pageable));
    }




}
