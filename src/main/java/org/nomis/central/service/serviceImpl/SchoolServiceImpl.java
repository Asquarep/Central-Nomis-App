package org.nomis.central.service.serviceImpl;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.bean.ColumnPositionMappingStrategy;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.zaxxer.hikari.HikariDataSource;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.nomis.central.domain.dto.SchoolDTO;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.domain.entity.School;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.nomis.central.repository.SchoolRepository;
import org.nomis.central.service.SchoolService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements SchoolService {
//    private final SchoolMapper schoolMapper;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final SchoolRepository repository;
    private final OrganisationUnitRepository organisationUnitRepository;
    private final Logger log = LoggerFactory.getLogger(SchoolServiceImpl.class);
    private final HikariDataSource hikariDataSource;
//    private final ApplicationCodesetRepository applicationCodesetRepository;
//    private final BulkPersist bulkPersist;
//    private final JdbcTemplate jdbcTemplate;
//    private final ApplicationProperties applicationProperties;
//    private final EntityManager entityManager;
    private static final String STR_ARCHIVED = "archived";
    private static final int UNARCHIVED = 0;
    private static final List<String> SEARCHABLE_FIELDS = Arrays.asList("name", "type");
//    private final ObjectMapper mapper = JsonUtility.getObjectMapperWriter();
//    @Value("${spring.jpa.properties.hibernate.jdbc.batch_size}")
//    private int batchSize;

    @Override
    public SchoolDTO findOneSchool(Long id) {
        School school = repository.findById(id).orElse(null);

        return getResponseDTO(school);
    }

    @Override
    public SchoolDTO saveSchool(SchoolDTO schoolDTO) {
        School school = School.fromDTO(schoolDTO);
        OrganisationUnit state = getOrganisationUnit(schoolDTO.getStateId());
        OrganisationUnit lga = getOrganisationUnit(schoolDTO.getLgaId());
        school.setStateUid(UUID.fromString(state.getOrganizationUuid()));
        school.setLgaUid(UUID.fromString(lga.getOrganizationUuid()));
        school.setUid(UUID.randomUUID());
        school = repository.save(school);

        return getResponseDTO(school);
    }

    private SchoolDTO getResponseDTO(School school) {
        if (school != null) {
            List<OrganisationUnit> organisationUnitList = organisationUnitRepository.findAll();
            SchoolDTO responseDTO = SchoolDTO.fromEntity(school);
            Optional<OrganisationUnit> state = organisationUnitList.stream()
                    .filter(org -> org.getId() == school.getStateId())
                    .findFirst();
            Optional<OrganisationUnit> lga = organisationUnitList.stream()
                    .filter(org -> org.getId() == school.getLgaId())
                    .findFirst();
            state.ifPresent(organisationUnit -> {
                responseDTO.setStateName(organisationUnit.getName());
                responseDTO.setStateId(organisationUnit.getId());
            });
            lga.ifPresent(organisationUnit -> {
                responseDTO.setLgaName(organisationUnit.getName());
                responseDTO.setLgaId(organisationUnit.getId());
            });

            return responseDTO;
        }

        return new SchoolDTO();
    }

    @Override
    public void deleteSchool(Long id) {
        repository.findById(id).orElseThrow(() -> new EntityNotFoundException("School not found"));
        repository.deleteById(id);
    }

    @Override
    public Page<SchoolDTO> findAllSchools(String name, Pageable pageable) {
        List<SchoolDTO> responseDTOs = new ArrayList<>();
        List<OrganisationUnit> stateList = organisationUnitRepository.findByOrganisationsByLevel(2L, UNARCHIVED);
        List<OrganisationUnit> lgaList = organisationUnitRepository.findByOrganisationsByLevel(3L, UNARCHIVED);

        Page<School> schoolList = repository.findAll(pageable);
        if (name != null) {
            schoolList = repository.findByNameContaining(name, pageable);
        }
        for (School school : schoolList) {
            SchoolDTO responseDTO = SchoolDTO.fromEntity(school);
            Optional<OrganisationUnit> state = stateList.stream()
                    .filter(org -> Objects.equals(org.getId(), school.getStateId()))
                    .findFirst();
            state.ifPresent(orgUnit -> {
                responseDTO.setStateName(orgUnit.getName());
                responseDTO.setStateId(orgUnit.getId());
            });
            Optional<OrganisationUnit> lga = lgaList.stream()
                    .filter(org -> Objects.equals(org.getId(), school.getLgaId()))
                    .findFirst();
            lga.ifPresent(orgUnit -> {
                responseDTO.setLgaName(orgUnit.getName());
                responseDTO.setLgaId(orgUnit.getId());
            });
            responseDTOs.add(responseDTO);
        }
        stateList.clear();
        lgaList.clear();

        return new PageImpl<>(responseDTOs, pageable, responseDTOs.size());
    }

//    @Override
//    public List<SchoolDTO> findAllSchoolsForDownload(String name) {
//        List<SchoolDTO> responseDTOs = new ArrayList<>();
//        List<OrganisationUnit> stateList = organisationUnitRepository.findByOrganisationsByLevel(2L, UNARCHIVED);
//        List<OrganisationUnit> lgaList = organisationUnitRepository.findByOrganisationsByLevel(3L, UNARCHIVED);
//
//        List<School> schoolList = repository.findAll();
//        if (name != null) {
//            schoolList = repository.findByNameContaining(name, Pageable.unpaged()).getContent();
//        }
//        for (School school : schoolList) {
//            SchoolDTO responseDTO = SchoolDTO.fromEntity(school);
//            Optional<OrganisationUnit> state = stateList.stream()
//                    .filter(org -> Objects.equals(org.getId(), school.getStateId()))
//                    .findFirst();
//            state.ifPresent(orgUnit -> {
//                responseDTO.setStateName(orgUnit.getName());
//                responseDTO.setStateId(orgUnit.getId());
//            });
//            Optional<OrganisationUnit> lga = lgaList.stream()
//                    .filter(org -> Objects.equals(org.getId(), school.getLgaId()))
//                    .findFirst();
//            lga.ifPresent(orgUnit -> {
//                responseDTO.setLgaName(orgUnit.getName());
//                responseDTO.setLgaId(orgUnit.getId());
//            });
//            responseDTOs.add(responseDTO);
//        }
//        stateList.clear();
//        lgaList.clear();
//
//        return responseDTOs;
//    }

/*
        @Override
    public SchoolDTO updateSchool(SchoolDTO schoolDTO, Long id) {
        OrganisationUnit state = getOrganisationUnit(schoolDTO.getStateId());
        OrganisationUnit lga = getOrganisationUnit(schoolDTO.getLgaId());
        Optional<School> school  = repository.findById(schoolDTO.getId()).map(existingSchool -> {
//            schoolMapper.partialUpdate(existingSchool, schoolDTO);
            existingSchool.setStateUid(UUID.fromString(state.getOrganizationUuid()));
            existingSchool.setLgaUid(UUID.fromString(lga.getOrganizationUuid()));
            existingSchool.setName(schoolDTO.getName());

            return existingSchool;
        }).map(repository::save);
        if (school.isPresent()) {
            return getResponseDTO(school.get());
        }

        return new SchoolDTO();
    }*/

    @Override
    public Boolean checkIfSchoolExists(String name, Long stateId, Long lgaId) {
        Optional<School> school = repository.getByNameAndStateIdAndLgaId(name, stateId, lgaId);
        Boolean status = false;
        if (school.isPresent()) {
            status = true;
        }
        return status;
    }

    private OrganisationUnit getOrganisationUnit(Long orgUnitId) {
        return organisationUnitRepository
                .findByIdAndArchived(orgUnitId, UNARCHIVED).orElse(null);
    }

   /* @Override
    public boolean importSchoolData(String filePath, String fileExtension) {
        boolean status = false;
        File file = new File(filePath);
        if (file.exists()) {
            try (InputStream inputStream = Files.newInputStream(file.toPath())){
                if (fileExtension.equalsIgnoreCase(".csv")) {
                    status = importCsvData(inputStream);
                } else if (fileExtension.contains("xls")) {
                    status = importExcelData(inputStream);
                }
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        return status;
    }



    private boolean importCsvData(InputStream fileInputStream) {
        try (Reader reader = new InputStreamReader(fileInputStream)) {
            ColumnPositionMappingStrategy<SchoolCsvMapper> strategy = new ColumnPositionMappingStrategy<>();
            strategy.setType(SchoolCsvMapper.class);
            String[] fields = {"SN", "SCHOOL_NAME", "SCHOOL_TYPE", "STATE", "LGA", "SCHOOL_ADDRESS"};
            strategy.setColumnMapping(fields);
            CsvToBean<SchoolCsvMapper> csvToBean = new CsvToBeanBuilder<SchoolCsvMapper>(reader).withSkipLines(1).withMappingStrategy(strategy).withIgnoreLeadingWhiteSpace(true).build();
            List<SchoolCsvMapper> schoolCsvMapperList = csvToBean.parse();
            List<School> schoolList = new ArrayList<>();
            List<School> dbSchoolList = repository.findAll();
            schoolCsvMapperList.forEach(schoolCsvMapper -> {
                School school = getSchoolData(schoolCsvMapper.getName(), schoolCsvMapper.getType(),
                        schoolCsvMapper.getState(), schoolCsvMapper.getLga(), schoolCsvMapper.getAddress(), dbSchoolList);
                schoolList.add(school);
            });
            List<School> importedSchools = repository.saveAll(schoolList);

            return importedSchools.isEmpty();
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        return false;
    }


    private boolean importExcelData(InputStream fileInputStream) {
        try (Workbook workbook = WorkbookFactory.create(fileInputStream)) {
            List<School> schoolList = new ArrayList<>();
            List<School> dbSchoolList = repository.findAll();
            Sheet sheet = workbook.getSheetAt(0);
            String schName;
            String schState;
            String schLga;
            String schAddress;
            String schType;
            for (Row row : sheet) {
                if (row.getRowNum() >= 1) {
                    schName = StringUtils.trimToEmpty(row.getCell(1).toString());
                    schType = StringUtils.trimToEmpty(row.getCell(2).toString());
                    schState = StringUtils.trimToEmpty(row.getCell(3).toString());
                    schLga = StringUtils.trimToEmpty(row.getCell(4).toString());
                    schAddress = StringUtils.trimToEmpty(row.getCell(5).toString());
                    School school = getSchoolData(schName, schType, schState, schLga, schAddress, dbSchoolList);
                    if (school.getName() != null && school.getLgaId() != null) {
                        schoolList.add(school);
                    }
                }
            }
            Set<School> schoolSet = new LinkedHashSet<>(schoolList);

            if (!schoolSet.isEmpty()) {
                List<School> importedSchools = repository.saveAll(schoolSet);
                if (!importedSchools.isEmpty()) {
                    return true;
                }
            } else {
                return true;
            }
        } catch (IOException exception) {
            exception.printStackTrace();
            return false;
        }

        return false;
    }

    private School getSchoolData(String schName, String schType, String schState, String schLga, String schAddress,
                                 List<School> dbSchoolList) {
        School school = new School();
//        Optional<OrganisationUnit> organisationUnit = organisationUnitRepository.findByNameAndArchived(schState, 0);
        Optional<OrganisationUnit> organisationUnit = organisationUnitRepository.findByNameAndArchivedAndOrganisationUnitLevelId(schState, 0, 2L);
        organisationUnit.ifPresent(orgUnit -> {
            school.setStateId(orgUnit.getId());
            Optional<OrganisationUnit> lgaOrg = organisationUnitRepository.findByNameAndParentOrganisationUnitIdAndArchived(schLga, school.getStateId(), 0);
            lgaOrg.ifPresent(unit -> {
                Optional<School> optionalSchool = dbSchoolList.stream()
                                .filter(sch -> sch.getName().equalsIgnoreCase(schName)
                                && Objects.equals(sch.getStateId(), orgUnit.getId()) &&
                                        Objects.equals(sch.getLgaId(), unit.getId()))
                                        .findFirst();
                if (!optionalSchool.isPresent()) {
                    school.setName(schName);
                    if (schType != null) {
                        school.setType(schType);
                    }
                    school.setLgaId(unit.getId());
                    school.setAddress(schAddress);
                    school.setArchived(UNARCHIVED);
                    school.setUid(UUID.randomUUID());
                }
            });
        });

        return school;
    }

    @Override
    public void exportSchoolToJson(String exportDirectory) {
        List<School> schoolList = jdbcTemplate.query(FetchQuery.SCHOOL_QUERY, new EntityResultMapper());

        writeSchool(schoolList, exportDirectory);
    }

    @Override
    public void importSchoolFromJson(String jsonFilePath) throws IOException {
        try (JsonParser parser = new JsonFactory().createParser(new FileReader(jsonFilePath))) {
            List<School> schoolList = new ArrayList<>();
            if (parser.nextToken() == JsonToken.START_ARRAY) {
                while (parser.nextToken() != JsonToken.END_ARRAY) {
                    if (parser.currentToken() != JsonToken.START_OBJECT) {
                        throw new RuntimeException("Expected content to be an object");
                    }
                    School school = new School();
                    mapSchool(school, parser);
                    schoolList.add(school);
                }
            }

            upsertSchool(schoolList);

        } catch (Exception e) {
            log.error("Error importing school data: {}", e.getMessage());
            e.printStackTrace();
        }
    }


    private void writeSchool(List<School> schoolList, String exportDirectory) {
        try {
            ObjectMapper objectMapper = JsonUtility.getObjectMapperWriter();
            String temp = exportDirectory + ConstantUtility.SCHOOL_EXPORT_FILENAME;
            File inputFile = new File(temp);
            try (BufferedOutputStream bos = new BufferedOutputStream(Files.newOutputStream(inputFile.toPath()));
                 JsonGenerator jsonGenerator = objectMapper.createGenerator(bos, JsonEncoding.UTF8)) {
                jsonGenerator.useDefaultPrettyPrinter();
                jsonGenerator.writeStartArray();
                for (School school : schoolList) {
                    try {
                        buildSchool(jsonGenerator, school);
                    } catch (org.json.JSONException | IOException e) {
                        log.error("Error generating school JSON: {}", e.getMessage());
                    }
                }
                jsonGenerator.writeEndArray();
            } catch (IOException e) {
                log.error("Error writing school to a JSON file: {}", e.getMessage());
            }
        } catch (Exception e) {
            log.error("Error mapping school: {}", e.getMessage());
        }

    }

    private void buildSchool(JsonGenerator jsonGenerator, School school) throws org.json.JSONException, IOException {
        jsonGenerator.writeStartObject();
        jsonGenerator.writeStringField("uid", school.getUid().toString());
        jsonGenerator.writeStringField("name", school.getName());
        jsonGenerator.writeStringField("address", school.getAddress());
        jsonGenerator.writeNumberField("stateId", school.getStateId());
        jsonGenerator.writeNumberField("lgaId", school.getLgaId());
        jsonGenerator.writeStringField("stateUid", school.getStateUid().toString());
        jsonGenerator.writeStringField("lgaUid", school.getLgaUid().toString());
        jsonGenerator.writeStringField("type", school.getType());
        jsonGenerator.writeNumberField(STR_ARCHIVED, school.getArchived());
        jsonGenerator.writeStringField("createdBy", school.getCreatedBy());
        jsonGenerator.writeStringField("modifiedBy", school.getModifiedBy());
        jsonGenerator.writeStringField("dateCreated", school.getDateCreated().toString());
        jsonGenerator.writeStringField("dateModified", school.getDateModified().toString());
        jsonGenerator.writeEndObject();
    }

    private void mapSchool(School school, JsonParser parser) throws org.json.JSONException, IOException {
        while (parser.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = parser.getCurrentName();
            parser.nextToken();
            if (fieldName.equals("uid")) {
                school.setUid(UUID.fromString(parser.getText()));
            }
            if (fieldName.equals("name")) {
                school.setName(parser.getText());
            }
            if (fieldName.equals("address")) {
                school.setAddress(parser.getText());
            }
            if (fieldName.equals("stateId")) {
                school.setStateId(parser.getLongValue());
            }
            if (fieldName.equals("lgaId")) {
                school.setLgaId(parser.getLongValue());
            }
            if (fieldName.equals("stateUid")) {
                school.setStateUid(UUID.fromString(parser.getText()));
            }
            if (fieldName.equals("lgaUid")) {
                school.setLgaUid(UUID.fromString(parser.getText()));
            }
            if (fieldName.equals("type")) {
                school.setType(parser.getText());
            }
            if (fieldName.equals(STR_ARCHIVED)) {
                school.setArchived(parser.getIntValue());
            }
            if (fieldName.equals("createdBy")) {
                school.setCreatedBy(parser.getText());
            }
            if (fieldName.equals("modifiedBy")) {
                school.setModifiedBy(parser.getText());
            }
            if (fieldName.equals("dateCreated")) {
                school.setDateCreated(LocalDateTime.parse(parser.getText(), DateTimeFormatter.ISO_DATE_TIME));
            }
            if (fieldName.equals("dateModified")) {
                school.setDateModified(LocalDateTime.parse(parser.getText(), DateTimeFormatter.ISO_DATE_TIME));
            }
        }
    }

    private void upsertSchool(List<School> schoolList) {
        List<School> dbList = repository.findAll();
        List<School> filteredList = new ArrayList<>();
        for (School school : schoolList) {
            Optional<School> optional = dbList.stream()
                    .filter(data -> data.getUid().compareTo(school.getUid()) == 0).findFirst();
            optional.ifPresent(update -> school.setId(update.getId()));
            filteredList.add(school);
        }

        bulkPersist.jdbcBatchInsert(filteredList, bulkUpsert);
    }

    public Consumer<List<School>> bulkUpsert = new Consumer<List<School>>() {

        @Override
        public void accept(List<School> schoolList) {

            try (Connection connection = hikariDataSource.getConnection();
                 PreparedStatement ps = connection.prepareStatement(UpsertQuery.SCHOOL_QUERY);
            ) {
                int counter = 0;
                for (School object : schoolList) {
                    ps.clearParameters();
                    ps.setString(1, object.getCreatedBy());
                    ps.setTimestamp(2, Timestamp.from(object.getDateCreated().toInstant(ZoneOffset.UTC)));
                    ps.setTimestamp(3, Timestamp.from(object.getDateModified().toInstant(ZoneOffset.UTC)));
                    ps.setString(4, object.getModifiedBy());
                    ps.setString(5, object.getAddress());
                    ps.setInt(6, object.getArchived());
                    ps.setLong(7, object.getLgaId());
                    ps.setLong(8, object.getStateId());
                    ps.setString(9, object.getName());
                    ps.setString(10, object.getType());
                    ps.setObject(11, object.getUid(), Types.OTHER);
                    ps.setObject(12, object.getStateUid());
                    ps.setObject(13, object.getLgaUid());
                    ps.setString(14, object.getName());
                    ps.setString(15, object.getAddress());
                    ps.setString(16, object.getType());
                    ps.setObject(17, object.getStateUid());
                    ps.setObject(18, object.getLgaUid());
                    ps.setString(19, object.getModifiedBy());
                    ps.setTimestamp(20, Timestamp.from(object.getDateModified().toInstant(ZoneOffset.UTC)));
                    ps.setInt(21, object.getArchived());

                    ps.addBatch();
                    if ((counter + 1) % batchSize == 0 || (counter + 1) == schoolList.size()) {
                        ps.executeBatch();
                        ps.clearBatch();
                    }
                    counter++;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    static class EntityResultMapper implements ResultSetExtractor<List<School>> {

        @Override
        public List<School> extractData(ResultSet rs) throws SQLException, DataAccessException {
            List<School> schoolList = new ArrayList<>();
            while (rs.next()) {
                School school = new School();
                school.setName(rs.getString("name"));
                school.setAddress(rs.getString("address"));
                school.setLgaId(rs.getLong("lga_id"));
                school.setStateId(rs.getLong("state_id"));
                school.setLgaUid(rs.getObject("lga_uid", UUID.class));
                school.setStateUid(rs.getObject("state_uid", UUID.class));
                school.setType(rs.getString("type"));
                school.setUid(rs.getObject("uid", UUID.class));
                school.setArchived(rs.getInt(STR_ARCHIVED));
                school.setCreatedBy(rs.getString("created_by"));
                school.setDateCreated(rs.getDate("date_created").toLocalDate().atTime(LocalTime.now()));
                school.setModifiedBy(rs.getString("modified_by"));
                school.setDateModified(rs.getDate("date_modified").toLocalDate().atTime(LocalTime.now()));

                schoolList.add(school);
            }

            return schoolList;
        }
    }


    @SuppressWarnings("unchecked")
    public List<Object[]> getSchoolsAndStudentCounts() {
        String countStudentInASchool = "WITH student_schools AS (\n" +
                "  SELECT \n" +
                "     COALESCE(fd.data->'name_school'->>'name', hm.details->'school_name'->>'name') AS school_name,\n" +
                "     hm.id AS household_member_id\n" +
                "   FROM household_member hm\n" +
                "   JOIN encounter e ON hm.id = e.household_member_id\n" +
                "   JOIN form_data fd ON e.id = fd.encounter_id\n" +
                "   WHERE COALESCE(fd.data->'name_school'->>'name', hm.details->'school_name'->>'name') IS NOT NULL\n" +
                "   AND EXTRACT(YEAR FROM AGE(CURRENT_DATE, TO_DATE(REPLACE(hm.details ->> 'dob', '\"', ''), 'YYYY-MM-DD'))) BETWEEN 5 AND 20\n" +
                "   AND hm.household_member_type = 2" +
                ")\n" +
                "SELECT \n" +
                "   s.name AS school_name,\n" +
                "   s.id AS school_id,\n" +
                "   COUNT(DISTINCT ss.household_member_id) AS student_count\n" +
                "FROM school s\n" +
                "JOIN student_schools ss ON s.name = ss.school_name\n" +
                "WHERE s.archived = 0 \n"+
                "GROUP BY s.id\n" +
                "ORDER BY s.id";

        Query query = entityManager.createNativeQuery(countStudentInASchool);
        return query.getResultList();
    }


    @Override
    public List<SchoolCountResponse> getAllSchoolsWithStudentCounts() {
    List<Object[]> results = getSchoolsAndStudentCounts();
    return results.stream()
            .map(result -> new SchoolCountResponse((String) result[0], ((Number) result[1]).longValue(),((Number) result[2]).longValue()))
            .collect(Collectors.toList());
}



    @SuppressWarnings("unchecked")
    public List <Object[]> getSchoolWithEachStudent(Long schoolId) {
        String countStudentInASchool = "WITH student_schools AS (  \n" +
                "    SELECT   \n" +
                "        COALESCE(fd.data->'name_school'->>'name', hm.details->'school_name'->>'name') AS school_name,  \n" +
                "        hm.id AS household_member_id, \n" +
                "        hm.details ->>'unique_id' AS student_id, \n" +
                "        hm.household_id AS household_id,\n" +
                "        hm.details->>'firstName' AS student_name \n" +
                "    FROM household_member hm  \n" +
                "    JOIN encounter e ON hm.id = e.household_member_id  \n" +
                "    JOIN form_data fd ON e.id = fd.encounter_id  \n" +
                "    WHERE COALESCE(fd.data->'name_school'->>'name', hm.details->'school_name'->>'name') IS NOT NULL  \n" +
                "    AND EXTRACT(YEAR FROM AGE(CURRENT_DATE, TO_DATE(REPLACE(hm.details ->> 'dob', '\\\\', ''), 'YYYY-MM-DD'))) BETWEEN 5 AND 20  \n" +
                "    AND hm.household_member_type = 2  \n" +
                ")  \n" +
                "SELECT   \n" +
                "    s.name AS school_name,  \n" +
                "    s.id AS school_id,  \n" +
                "    ss.student_id, \n" +
                "    ss.household_member_id,\n" +
                "    ss.household_id,\n" +
                "    ss.student_name \n" +
                "FROM school s  \n" +
                "JOIN student_schools ss ON s.name = ss.school_name  \n" +
                "WHERE s.id = :schoolId  \n" +
                "AND s.archived = 0 \n"+
                "GROUP BY s.id, ss.student_id, ss.household_member_id, ss.household_id, s.name, ss.student_name ";

        Query query = entityManager.createNativeQuery(countStudentInASchool);
        query.setParameter("schoolId", schoolId);
        return query.getResultList();
    }


    @Override
    public List<SchoolCountResponse> getAllSchoolsWithEachStudent(Long id) {
        List<Object[]> results = getSchoolWithEachStudent(id);
        return results.stream()
                .map(result -> new SchoolCountResponse(
                        (String) result[0],
                        ((Number) result[1]).longValue(),
                        (String) result[2],
                        ((Number) result[3]).longValue(),
                        ((Number) result[4]).longValue(),
                        (String) result[5]
                ))
                .collect(Collectors.toList());
    }



    @Override
    @Transactional
    public School mergeSchools(MergeSchoolDTO mergeSchoolDTO) {
        List<School> schoolsToMerge = repository.findAllById(mergeSchoolDTO.getSchoolIds());
        if (schoolsToMerge.size() < 1) {
            throw new IllegalArgumentException("At least two schools are required for merging");
        }

        School primarySchool = schoolsToMerge.get(0);

        for (School school : schoolsToMerge) {
            updateSchoolReferences(school.getName(), mergeSchoolDTO.getNewSchoolName());
        }
        primarySchool.setName(mergeSchoolDTO.getNewSchoolName());

        for (int i = 1; i < schoolsToMerge.size(); i++) {
            repository.delete(schoolsToMerge.get(i));
        }

        return repository.save(primarySchool);
    }

    private void updateSchoolReferences(String oldSchoolName, String newSchoolName) {

        String updateHouseholdMemberQuery = "UPDATE household_member " +
                "SET details = jsonb_set(details, '{school_name,name}', to_jsonb(?)) " +
                "WHERE details->'school_name'->>'name' = ?";
        entityManager.createNativeQuery(updateHouseholdMemberQuery)
                .setParameter(1, newSchoolName)
                .setParameter(2, oldSchoolName)
                .executeUpdate();

        String updateFormDataQuery = "UPDATE form_data " +
                "SET data = jsonb_set(data, '{name_school,name}', to_jsonb(?)) " +
                "WHERE data->'name_school'->>'name' = ?";
        entityManager.createNativeQuery(updateFormDataQuery)
                .setParameter(1, newSchoolName)
                .setParameter(2, oldSchoolName)
                .executeUpdate();
    }*/

}
