package org.nomis.central.service;

import org.nomis.central.domain.dto.CboProjectDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.CboProject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.io.OutputStream;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface CboProjectService extends GenericService<CboProject, Long> {

    void saveProjectLocation(CboProjectDTO cboProjectDTO, Long id);
    void updateProjectLocation(CboProjectDTO cboProjectDTO, Long id);
    Page<CboProject> getCboProjects(Long cboId, Long donorId, Long implementerId, Pageable pageable);
    void switchCboProject(Long id);
    Optional<CboProject> findById(UUID uid);
    List<CboProjectDTO> getCboProjectsFromPage(Page<CboProject> page);
    void deleteById(String uid);
    void exportCboProjectsToJson(OutputStream outputStream);
    CboProject getCboProjectByUid(String uid);

    CboProject getCboById(Long id);

    PageDTO getPageQuery(Pageable pageable);

   // CboProject createCboProject(CboProjectDTO cboProjectDto);

    CboProjectDTO mapToCboProjectDTO(CboProject cboProject);
}
