package org.nomis.central.controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CboProjectDTO;
import org.nomis.central.domain.entity.CboProject;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.CboProjectRepository;
import org.nomis.central.service.CboProjectService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;


import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/v1/cbo-projects")
@Slf4j
@RequiredArgsConstructor
public class CboProjectController {
    private final CboProjectService cboProjectService;
    private final CboProjectRepository repository;
    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    @GetMapping(value = "/all")
    public ResponseEntity<List<CboProject>> getAll() {
        return ResponseEntity.ok(cboProjectService.findAll());
    }

    @GetMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('cbo_project_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<CboProjectDTO> getCboProjectById(@PathVariable Long id) {
        Optional<CboProject> optionalCboProject = repository.findByIdAndArchived(id, UN_ARCHIVED);
        if (!optionalCboProject.isPresent()) {
            throw new EntityNotFoundException("Record not found.");
        }

        return new ResponseEntity<>(CboProjectDTO.fromEntity(optionalCboProject.get()), HttpStatus.OK);
    }

    @GetMapping
//    @PreAuthorize("hasAnyAuthority('cbo_project_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<List<CboProjectDTO>> getCboProjects(@RequestParam(required = false, defaultValue = "0") Long cboId,
                                                              @RequestParam(required = false, defaultValue = "0") Long donorId,
                                                              @RequestParam(required = false, defaultValue = "0") Long implementerId,
                                                              @PageableDefault(30) Pageable pageable) {
        Page<CboProject> page = cboProjectService.getCboProjects(cboId, donorId, implementerId, pageable);
//        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        HttpHeaders headers = new HttpHeaders();
        return new ResponseEntity<>(cboProjectService.getCboProjectsFromPage(page), headers, HttpStatus.OK);
    }

    @GetMapping("/page-query")
//    @PreAuthorize("hasAnyAuthority('cbo_project_read', 'general_read', 'admin_read', 'all_permission')")
    public ResponseEntity<Page<CboProjectDTO>> pageQuery(Pageable pageable) {
        Page<CboProject> cboProjectPage = cboProjectService.findAll(pageable);
        List<CboProjectDTO> dtoList = cboProjectPage
                .stream()
                .map(CboProjectDTO::fromEntity).collect(Collectors.toList());

        return ResponseEntity.ok(new PageImpl<>(dtoList, pageable, cboProjectPage.getTotalElements()));
    }



    @GetMapping(value =  "/exportFile", produces = "application/json; charset=UTF-8")
    public void exportCboProjectFile(HttpServletResponse response) throws IOException {
        response.addHeader("Content-Disposition", "attachment; filename=Cbo-projects." + "json");
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.setHeader("Content-Type", "application/octet-stream");
            cboProjectService.exportCboProjectsToJson(response.getOutputStream());

    }


    @GetMapping("/{uid}")
    public ResponseEntity<CboProject> getCboProjectByUid(@PathVariable("uid")String uid) {
        CboProject cboProject = cboProjectService.getCboProjectByUid(uid);
        return ResponseEntity.ok(cboProject);
    }



    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
//    @PreAuthorize("hasAnyAuthority('cbo_project_write', 'admin_write', 'all_permission')")
    public ResponseEntity<CboProjectDTO> save(@Valid @RequestBody CboProjectDTO cboProjectDTO) {
        CboProject cboProject  = cboProjectService.save(CboProject.fromDto(cboProjectDTO));
        cboProjectService.saveProjectLocation(cboProjectDTO, cboProject.getId());

        return ResponseEntity.ok(CboProjectDTO.fromEntity(cboProject));
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
//    @PreAuthorize("hasAnyAuthority('cbo_project_write', 'admin_write', 'all_permission')")
    public void update(@Valid @RequestBody CboProjectDTO cboProjectDTO, @PathVariable Long id) {
        CboProject cboProject = CboProject.fromDto(cboProjectDTO);
        cboProjectService.update(cboProject, id);
        cboProjectService.updateProjectLocation(cboProjectDTO, id);
    }

    @PostMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('cbo_project_read', 'general_read', 'admin_read', 'all_permission')")
    public void switchCboProject(@PathVariable Long id) {
        cboProjectService.switchCboProject(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
//    @PreAuthorize("hasAnyAuthority('cbo_project_write', 'admin_write', 'all_permission')")
    public void delete(@PathVariable String id) {
        cboProjectService.deleteById(id);
    }

}
