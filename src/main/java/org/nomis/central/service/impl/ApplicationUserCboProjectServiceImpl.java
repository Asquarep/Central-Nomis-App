package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.ApplicationUserCboProjectDTO;
import org.nomis.central.domain.entity.ApplicationUserCboProject;
import org.nomis.central.repository.ApplicationUserCboProjectRepository;
import org.nomis.central.service.ApplicationUserCboProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.nomis.central.service.impl.CboServiceImpl.UN_ARCHIVED;


@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class ApplicationUserCboProjectServiceImpl implements ApplicationUserCboProjectService {
    private final ApplicationUserCboProjectRepository applicationUserCboProjectRepository;


    /**
     *
     * @param applicationUserCboProjectDTO
     * @return
     */
    //assign a cboProject to a user
    public List<ApplicationUserCboProject> save(ApplicationUserCboProjectDTO applicationUserCboProjectDTO) {
        List<ApplicationUserCboProject> applicationUserCboProjects = applicationUserCboProjectRepository.findAllByApplicationUserIdAndArchivedOrderByIdAsc(applicationUserCboProjectDTO.getApplicationUserId(), UN_ARCHIVED);
        if (!applicationUserCboProjects.isEmpty()) {
            applicationUserCboProjectRepository.deleteAll(applicationUserCboProjects);
            applicationUserCboProjects.clear();
        }
        applicationUserCboProjectDTO.getCboProjectIds().forEach(cboProjectId -> {
            final ApplicationUserCboProject applicationUserCboProject = new ApplicationUserCboProject();
            applicationUserCboProject.setApplicationUserId(applicationUserCboProjectDTO.getApplicationUserId());
            applicationUserCboProject.setCboProjectId(cboProjectId);
            applicationUserCboProject.setArchived(UN_ARCHIVED);
            applicationUserCboProjects.add(applicationUserCboProject);
        });
        return applicationUserCboProjectRepository.saveAll(applicationUserCboProjects);
    }

}
