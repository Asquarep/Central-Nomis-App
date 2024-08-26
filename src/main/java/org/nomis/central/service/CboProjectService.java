package org.nomis.central.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.nomis.central.domain.dto.CboProjectDTO;
import org.nomis.central.domain.entity.CboProject;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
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


//    Optional<CboProject> findByCboIdAndDonorIdAndImplementerIdAndArchived(Long cboId, Long donorId, Long implementer, int archived);
//
//    void exportCboProject() throws IOException;
//    void importCboProjectFromJson(String jsonPath);
//    String exportCboProjectAsJson() throws JsonProcessingException;
//    void exportCboProjectAsJson(String exportDirectory) throws JsonProcessingException;


}
