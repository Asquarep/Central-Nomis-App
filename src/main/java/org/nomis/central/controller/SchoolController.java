package org.nomis.central.controller;

import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.SchoolDTO;
import org.nomis.central.repository.SchoolRepository;
import org.nomis.central.service.SchoolService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/schools")
public class SchoolController {
    private final SchoolRepository schoolRepository;
    private final SchoolService schoolService;

    @PostMapping(consumes = {"application/json", "application/merge-patch+json"})
//    @PreAuthorize("hasAnyAuthority('school_write', 'admin_write', 'all_permission')")
    public ResponseEntity<SchoolDTO> createSchool(@RequestBody SchoolDTO schoolDTO) throws URISyntaxException {
        if (schoolDTO.getId() != null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        SchoolDTO result = schoolService.saveSchool(schoolDTO);

        return ResponseEntity.created(new URI("/api/schools/" + result.getId()))
                .body(result);
    }

    @GetMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('school_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<SchoolDTO> getSchool(@PathVariable Long id) {
        SchoolDTO responseDTO = schoolService.findOneSchool(id);
        if (responseDTO == null || (responseDTO.getId() == null)) {
            return new ResponseEntity<>(responseDTO, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping
//    @PreAuthorize("hasAnyAuthority('school_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<SchoolDTO>> getSchools(@RequestParam(required = false) String name, @PageableDefault(100000) Pageable pageable) {
        Page<SchoolDTO> page = schoolService.findAllSchools(name, pageable);

        return ResponseEntity.ok().body(page.getContent());
    }
    @DeleteMapping("/{schoolId}")
//    @PreAuthorize("hasAnyAuthority('school_delete', 'admin_delete', 'all_permission')")
    public ResponseEntity<SchoolDTO> deleteSchool(@PathVariable Long schoolId) {
        SchoolDTO responseDTO = schoolService.findOneSchool(schoolId);
        if (responseDTO == null || responseDTO.getId() == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        schoolService.deleteSchool(schoolId);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/page-query")
    public ResponseEntity<PageDTO> pageQuerySchool(Pageable pageable) {
        return ResponseEntity.ok(schoolService.getPageQuerySchool(pageable));
    }
}
