package org.nomis.central.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.DonorDTO;
import org.nomis.central.domain.entity.Donor;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.service.DonorService;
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
@RequestMapping("/api/v1/donors")
@Slf4j
@RequiredArgsConstructor
public class DonorController {
    private final DonorService donorService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
//    @PreAuthorize("hasAnyAuthority('donor_write', 'admin_write', 'all_permission')")
    public ResponseEntity<DonorDTO> save(@RequestBody DonorDTO entityDTO) {

        Donor donor = Donor.fromDto(entityDTO);

        return ResponseEntity.ok(DonorDTO.fromEntity(donorService.save(donor)));
    }

    @GetMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('donor_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<DonorDTO> findById(@PathVariable("id") Long id) {
        Donor donor = donorService.findById(id).orElseThrow(() -> new EntityNotFoundException("Donor.class Id: " + String.valueOf(id)));
        return  ResponseEntity.ok(DonorDTO.fromEntity(donor));
    }

    @DeleteMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('donor_write', 'admin_write', 'all_permission')")
    public void delete(@PathVariable("id") Long id) {

        donorService.deleteById(id);
    }

    @GetMapping
//    @PreAuthorize("hasAnyAuthority('donor_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<DonorDTO>> list() {
        return ResponseEntity.ok(donorService.findAll().stream().map(
                DonorDTO::fromEntity).collect(Collectors.toList()
        ));
    }

    @GetMapping("/page-query")
//    @PreAuthorize("hasAnyAuthority('donor_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<Page<DonorDTO>> pageQuery(Pageable pageable) {
        Page<Donor> donorPage = donorService.findAll(pageable);
        List<DonorDTO> dtoList = donorPage
                .stream()
                .map(DonorDTO::fromEntity).collect(Collectors.toList());
        return ResponseEntity.ok(new PageImpl<>(dtoList, pageable, donorPage.getTotalElements()));
    }

    @PutMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('donor_write', 'admin_write', 'all_permission')")
    public ResponseEntity<DonorDTO> update(@RequestBody DonorDTO donorDTO, @PathVariable("id") Long id) {
        Donor donor = Donor.fromDto(donorDTO);
        return ResponseEntity.ok(DonorDTO.fromEntity(donorService.update(donor, id)));
    }


}
