package org.nomis.central.controller;

import org.nomis.central.domain.dto.SchoolDTO;
import org.nomis.central.repository.SchoolRepository;
import org.nomis.central.service.SchoolService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/v1/schools")
public class SchoolController {
    private static final String ENTITY_NAME = "school";
    private final Logger log = LoggerFactory.getLogger(SchoolController.class);
    private final SchoolRepository schoolRepository;
    @Value("NOMIS")
    private String applicationName;
    private final SchoolService schoolService;

    public SchoolController(SchoolRepository schoolRepository, SchoolService schoolService) {
        this.schoolRepository = schoolRepository;
        this.schoolService = schoolService;
    }


//    @GetMapping("/download/")
////    @PreAuthorize("hasAnyAuthority('school_read', 'general_read', 'admin_read', 'all_permission')")
//    public ResponseEntity<byte[]> downloadSchoolsExcel(@RequestParam(required = false) String name) throws IOException {
//        List<SchoolDTO> schools = schoolService.findAllSchoolsForDownload(name);
//
//        try (Workbook workbook = new XSSFWorkbook()) {
//            Sheet sheet = workbook.createSheet("Schools");
//
//
//            Row headerRow = sheet.createRow(0);
//            String[] columns = {"ID", "Name", "State", "LGA", "Address", "Type"};
//            for (int i = 0; i < columns.length; i++) {
//                Cell cell = headerRow.createCell(i);
//                cell.setCellValue(columns[i]);
//            }
//
//
//            int rowNum = 1;
//            for (SchoolDTO school : schools) {
//                Row row = sheet.createRow(rowNum++);
//
//                row.createCell(0).setCellValue(school.getId());
//                row.createCell(1).setCellValue(school.getName());
//                row.createCell(2).setCellValue(school.getStateName());
//                row.createCell(3).setCellValue(school.getLgaName());
//                row.createCell(4).setCellValue(school.getAddress());
//                row.createCell(5).setCellValue(school.getType());
//            }
//
//
//            for (int i = 0; i < columns.length; i++) {
//                sheet.autoSizeColumn(i);
//            }
//
//            ByteArrayOutputStream out = new ByteArrayOutputStream();
//            workbook.write(out);
//
//            HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
//            headers.setContentDispositionFormData("attachment", "schools.xlsx");
//
//            return ResponseEntity.ok()
//                    .headers(headers)
//                    .body(out.toByteArray());
//        }
//    }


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

    /*@PutMapping(consumes = {"application/json", "application/merge-patch+json"})
//    @PreAuthorize("hasAnyAuthority('school_write', 'admin_write', 'all_permission')")
    public ResponseEntity<SchoolDTO> updateSchool(@PathVariable(value = "id", required = false) final Long id,
                                                  @RequestBody SchoolDTO schoolDTO) throws URISyntaxException {
        if (schoolDTO.getId() == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        if (!Objects.equals(id, schoolDTO.getId())) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        if (!schoolRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        SchoolDTO result = schoolService.updateSchool(schoolDTO, id);

        return ResponseEntity
                .ok()
//                .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, schoolDTO.getId().toString()))
                .body(result);
    }
*/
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
//        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);

        return ResponseEntity.ok().body(page.getContent());
    }

/*    @PostMapping("/import")
//    @PreAuthorize("hasAnyAuthority('school_write', 'admin_write', 'all_permission')")
    public ResponseEntity<String> importSchool(@RequestParam("file") MultipartFile file) throws IOException {
        String filename = file.getOriginalFilename();
        String extension = filename.substring(filename.lastIndexOf(".") + 1);
        if (!extension.contains("xls")) {
            throw new BadRequestAlertException("Invalid file format", ENTITY_NAME, "fileinvalid");
        }
        String filePath = ConstantUtility.IMPORT_BASE_DIR + file.getOriginalFilename();
        file.transferTo(new File(filePath));
        boolean status = schoolService.importSchoolData(filePath, extension);

        if (status) {
            return ResponseEntity.ok().body("School data import completed successfully.");
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("School data import failed.");
    }*/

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
   /* @GetMapping("/get-school-with-student-counts")
    public ResponseEntity<List<SchoolCountResponse>> getSchoolsWithStudentCounts() {
        List<SchoolCountResponse> schoolInfoList = schoolService.getAllSchoolsWithStudentCounts();
        return ResponseEntity.ok(schoolInfoList);
    }

    @GetMapping("/get-school-with-each-student-details/{schoolId}")
    public ResponseEntity<List<SchoolCountResponse>> getSchoolsWithEachStudentDetails(@PathVariable Long schoolId) {
        List<SchoolCountResponse> schoolInfoList = schoolService.getAllSchoolsWithEachStudent(schoolId);
        return ResponseEntity.ok(schoolInfoList);
    }

    @PostMapping("/merge")
    public ResponseEntity<School> mergeSchools(@RequestBody MergeSchoolDTO mergeSchoolDTO) {
        School mergedSchool = schoolService.mergeSchools(mergeSchoolDTO);
        return ResponseEntity.ok(mergedSchool); }*/

}
