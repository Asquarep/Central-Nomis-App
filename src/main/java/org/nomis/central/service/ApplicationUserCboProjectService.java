package org.nomis.central.service;


import org.nomis.central.domain.dto.ApplicationUserCboProjectDTO;
import org.nomis.central.domain.entity.ApplicationUserCboProject;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ApplicationUserCboProjectService {
    //assign a cboProject to a user
    public List<ApplicationUserCboProject> save(ApplicationUserCboProjectDTO applicationUserCboProjectDTO) ;


}
