package org.nomis.central.service;


import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.SchoolDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;

@Service
public interface SchoolService {
    Page<SchoolDTO> findAllSchools(String name, Pageable pageable);
//    List<SchoolDTO> findAllSchoolsForDownload(String name);
    SchoolDTO findOneSchool(Long id);
    SchoolDTO saveSchool(SchoolDTO schoolDTO);
//    SchoolDTO updateSchool(SchoolDTO schoolDTO, Long id);
    void deleteSchool(Long id);
    Boolean checkIfSchoolExists(String name, Long stateId, Long lgaId);
    PageDTO getPageQuerySchool(Pageable pageable);
//    boolean importSchoolData(String filePath, String fileExtension);

//    void exportSchoolToJson(String exportDirectory);
//
//    void importSchoolFromJson(String jsonFilePath) throws IOException;

//    List<SchoolCountResponse> getAllSchoolsWithStudentCounts();
//
//    List<SchoolCountResponse> getAllSchoolsWithEachStudent(Long id);
//
//    @Transactional
//    School mergeSchools(MergeSchoolDTO mergeSchoolDTO);
}
