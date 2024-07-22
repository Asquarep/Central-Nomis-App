package org.nomis.central.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.nomis.central.domain.dto.CboProjectLocationDTO;
import org.nomis.central.domain.entity.CboProjectLocation;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public interface CboProjectLocationService {
    List<OrganisationUnit> getOrganisationUnitByCboProjectId();
    List<OrganisationUnit> getState();
    List<OrganisationUnit> getLga(Long stateId);
    List<CboProjectLocation> updateCboProjectLocation(List<CboProjectLocationDTO> cboProjectLocationDTOS);
    void save(CboProjectLocation cboProjectLocation);

//    void exportCboProjectLocation() throws IOException;
//    void importCboProjectLocationFromJson(String jsonPath);
//    String exportCboProjectLocationAsJson() throws JsonProcessingException;
//
//    void exportCboProjectLocationAsJson(String exportDirectory);
}
