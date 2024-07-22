package org.nomis.central.service;

import org.nomis.central.domain.entity.CaseManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public interface CaseManagerService extends GenericService<CaseManager, Long> {
    List<CaseManager> findByCaseManagerIdNot(Long caseManagerId);

    Page<CaseManager> findByCaseManagerIdNot(Long caseManagerId, Pageable pageable);

//    void exportCaseManagerToJson() throws IOException;
//
//    void importCaseManagerFromJson(String jsonFilePath) throws IOException;

    Page<CaseManager> findAll(String search, Pageable pageable);

    Page<CaseManager> findByDesignation(String designation, Pageable pageable);

    Page<CaseManager> findByAnyOfTheDesignations(Pageable pageable);
}
