package org.nomis.central.service.serviceImpl;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zaxxer.hikari.HikariDataSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.entity.CaseManager;
import org.nomis.central.domain.entity.User;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.CaseManagerRepository;
import org.nomis.central.service.CaseManagerService;
import org.nomis.central.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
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
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;


@Service
@RequiredArgsConstructor
@Slf4j
public class CaseManagerServiceImpl implements CaseManagerService {
    private final CaseManagerRepository repository;
    private final UserServiceImpl userService;
    private final JdbcTemplate jdbcTemplate;
    private final HikariDataSource hikariDataSource;
//    private final BulkPersist bulkPersist;
//    private final ApplicationProperties applicationProperties;
//    @Value("${spring.jpa.properties.hibernate.jdbc.batch_size}")
//    private int batchSize;
    private static  final String STR_ARCHIVED = "archived";
    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    @Override
    public CaseManager save(CaseManager entity) {
        boolean nameExist = repository.managerExists(entity.getFirstName(), entity.getLastName(), entity.getPhoneNumber(), entity.getCboProjectId());
        if (nameExist) {
            throw new EntityAlreadyExistException("CaseManager Already exists");
        }

        if (entity.getCboProjectId() == null) {
            Long cboProjectId = getCurrentCboProjectId();
            entity.setCboProjectId(cboProjectId);
        }
        entity.setArchived(UN_ARCHIVED);
        entity.setUid(UUID.randomUUID());
        log.info("Saving case manager {}", entity);

        return repository.save(entity);
    }

    @Override
    public List<CaseManager> save(List<CaseManager> entities) {
        Set<CaseManager> caseManagers = new HashSet<>();

        entities.forEach(entity ->{
            boolean nameExist = repository.managerExists(entity.getFirstName(), entity.getLastName(), entity.getPhoneNumber(), entity.getCboProjectId());
            entity.setUid(UUID.randomUUID());
            entity.setArchived(UN_ARCHIVED);
            if (entity.getCboProjectId() == null) {
                Long cboProjectId = getCurrentCboProjectId();
                entity.setCboProjectId(cboProjectId);
            }
            if (!nameExist){
                caseManagers.add(entity);
            }
        });

        return (List<CaseManager>) repository.saveAll(caseManagers);
    }

    @Override
    public void deleteById(Long id) {
        Optional<CaseManager> caseManager = repository.findById(id);
        if (caseManager.isPresent()) {
            CaseManager updated = caseManager.get();
            updated.setArchived(ARCHIVED);
            repository.save(updated);
        }
    }


    @Override
    public Optional<CaseManager> findById(Long id) {
        return repository.findById(id);

    }

    @Override
    public List<CaseManager> findAll() {
        return repository.findAllByArchived(UN_ARCHIVED);
    }

    @Override
    public Page<CaseManager> findAll(Pageable pageable) {
        return findAll("*", pageable);
    }

    @Override
    public Page<CaseManager> findAll(String search, Pageable pageable) {
        if (search == null || search.equalsIgnoreCase("*")) {
            return repository.findAllByArchived(UN_ARCHIVED, pageable);
        }
        search = "%" + search + "%";

        return repository.findAllByArchivedAndSearchParameterOrderByIdDesc(search, UN_ARCHIVED, pageable);
    }

    @Override
    public CaseManager update(CaseManager entity, Long id) {
        Optional<CaseManager> caseManager = repository.findById(id);
        if (caseManager.isPresent()) {
            Long projectId = getCurrentCboProjectId();
            entity.setId(caseManager.get().getId());
            entity.setUid(caseManager.get().getUid());
            entity.setArchived(UN_ARCHIVED);
            entity.setCboProjectId(projectId);
            entity =  repository.save(entity);
        }
        return entity;
    }

    private Long getCurrentCboProjectId() {
        Optional<User> user = Optional.ofNullable(userService.getCurrentLoggedInUser());
        if (!user.isPresent()) {
            throw new EntityNotFoundException("Invalid cbo project: ");
        }

        return  user.get().getCurrentCboProjectId();
    }

    @Override
    public List<CaseManager> findByCaseManagerIdNot(Long caseManagerId) {

        return repository.findByIdNotAndArchived(caseManagerId, UN_ARCHIVED);
    }

    @Override
    public Page<CaseManager> findByCaseManagerIdNot(Long caseManagerId, Pageable pageable) {

        return repository.findByIdNotAndArchived(caseManagerId, UN_ARCHIVED, pageable);
    }
//    @Override
//    public Page<CaseManager> findByDesignation(String designation, Pageable pageable) {
//
//        return repository.findByDesignation(designation, UN_ARCHIVED, pageable);
//    }

    @Override
    public Page<CaseManager> findByDesignation(String designation, Pageable pageable) {

        return repository.findByDesignation(designation, UN_ARCHIVED, pageable);
    }
    @Override
    public Page<CaseManager> findByAnyOfTheDesignations(Pageable pageable) {

        return repository.findByAnyOfTheDesignations(UN_ARCHIVED, pageable);
    }


//    public void exportCaseManagerToJson() throws IOException {
//        List<CaseManager> caseManagerList = jdbcTemplate.query(FetchQuery.SCHOOL_QUERY, new EntityResultMapper());
//
//        writeCaseManager(caseManagerList);
//    }
//
//    public void importCaseManagerFromJson(String jsonFilePath) throws IOException {
//        try (JsonParser parser = new JsonFactory().createParser(new FileReader(jsonFilePath))) {
//                List<CaseManager> managerList = new ArrayList<>();
//                if (parser.nextToken() == JsonToken.START_ARRAY) {
//                while (parser.nextToken() != JsonToken.END_ARRAY) {
//                    if (parser.currentToken() != JsonToken.START_OBJECT) {
//                        throw new RuntimeException("Expected content to be an object");
//                    }
//                    CaseManager manager = new CaseManager();
//                    mapCaseManager(manager, parser);
//                    managerList.add(manager);
//                }
//            }
//
//            upsertCaseManager(managerList);
//
//        } catch (Exception e) {
//            log.error("Error importing school data: {}", e.getMessage());
//            e.printStackTrace();
//        }
//    }
//
//    private void writeCaseManager(List<CaseManager> managerList) throws org.json.JSONException, IOException {
//        ObjectMapper objectMapper = JsonUtility.getObjectMapperWriter();
//        String temp = ConstantUtility.EXPORT_BASE_DIR + ConstantUtility.SCHOOL_EXPORT_FILENAME;
//        File inputFile = new File(temp);
//        try (BufferedOutputStream bos = new BufferedOutputStream(Files.newOutputStream(inputFile.toPath()));
//             JsonGenerator jsonGenerator = objectMapper.createGenerator(bos, JsonEncoding.UTF8)) {
//            jsonGenerator.useDefaultPrettyPrinter();
//            jsonGenerator.writeStartArray();
//            for (CaseManager manager : managerList) {
//                try {
//                    jsonGenerator.writeStartObject();
//                    jsonGenerator.writeStringField("uid", manager.getUid().toString());
//                    jsonGenerator.writeStringField("first_name", manager.getFirstName());
//                    jsonGenerator.writeStringField("last_name", manager.getLastName());
//                    jsonGenerator.writeStringField("designation", manager.getDesignation());
//                    jsonGenerator.writeStringField("phone_number", manager.getPhoneNumber());
//                    jsonGenerator.writeStringField("gender", manager.getGender());
//                    jsonGenerator.writeNumberField("cbo_project_id", manager.getCboProjectId());
//                    jsonGenerator.writeNumberField(STR_ARCHIVED, manager.getArchived());
//                    jsonGenerator.writeStringField("createdBy", manager.getCreatedBy());
//                    jsonGenerator.writeStringField("modifiedBy", manager.getModifiedBy());
//                    jsonGenerator.writeStringField("dateCreated", manager.getDateCreated().toString());
//                    jsonGenerator.writeStringField("dateModified", manager.getDateModified().toString());
//                    jsonGenerator.writeEndObject();
//                } catch (org.json.JSONException | IOException e) {
//                    log.error("Error generating school JSON: {}", e.getMessage());
//                }
//            }
//            jsonGenerator.writeEndArray();
//        } catch (IOException e) {
//            log.error("Error writing school to a JSON file: {}", e.getMessage());
//        }
//
//    }
//
//    private void mapCaseManager(CaseManager manager, JsonParser parser) throws org.json.JSONException, IOException {
//        while (parser.nextToken() != JsonToken.END_OBJECT) {
//            String fieldName = parser.getCurrentName();
//            parser.nextToken();
//            if (fieldName.equals("uid")) {
//                manager.setUid(UUID.fromString(parser.getText()));
//            }
//            if (fieldName.equals("first_name")) {
//                manager.setFirstName(parser.getText());
//            }
//            if (fieldName.equals("last_name")) {
//                manager.setLastName(parser.getText());
//            }
//            if (fieldName.equals("designation")) {
//                manager.setDesignation(parser.getText());
//            }
//            if (fieldName.equals("phone_number")) {
//                manager.setPhoneNumber(parser.getText());
//            }
//            if (fieldName.equals("gender")) {
//                manager.setGender(parser.getText());
//            }
//            if (fieldName.equals("cbo_project_id")) {
//                manager.setCboProjectId(parser.getLongValue());
//            }
//            if (fieldName.equals(STR_ARCHIVED)) {
//                manager.setArchived(parser.getIntValue());
//            }
//            if (fieldName.equals("createdBy")) {
//                manager.setCreatedBy(parser.getText());
//            }
//            if (fieldName.equals("modifiedBy")) {
//                manager.setModifiedBy(parser.getText());
//            }
//            if (fieldName.equals("dateCreated")) {
//                manager.setDateCreated(LocalDateTime.parse(parser.getText(), DateTimeFormatter.ISO_DATE_TIME));
//            }
//            if (fieldName.equals("dateModified")) {
//                manager.setDateModified(LocalDateTime.parse(parser.getText(), DateTimeFormatter.ISO_DATE_TIME));
//            }
//        }
//    }
//
//    public Consumer<List<CaseManager>> bulkUpsert = new Consumer<List<CaseManager>>(){
//
//        @Override
//        public void accept(List<CaseManager> managerList) {
//
//            try (Connection connection = hikariDataSource.getConnection();
//                 PreparedStatement ps = connection.prepareStatement(UpsertQuery.CASE_MANAGER_QUERY);
//            ){
//                int counter = 0;
//                for (CaseManager object : managerList) {
//                    ps.clearParameters();
//                    ps.setString(1, object.getFirstName());
//                    ps.setString(2, object.getLastName());
//                    ps.setString(3, object.getDesignation());
//                    ps.setString(4, object.getPhoneNumber());
//                    ps.setString(5, object.getGender());
//                    ps.setInt(6, object.getArchived());
//                    ps.setLong(7, object.getCboProjectId());
//                    ps.setString(8, object.getCreatedBy());
//                    ps.setTimestamp(9, Timestamp.from(object.getDateCreated().toInstant(ZoneOffset.UTC)));
//                    ps.setString(10, object.getModifiedBy());
//                    ps.setTimestamp(11, Timestamp.from(object.getDateModified().toInstant(ZoneOffset.UTC)));
//                    ps.setObject(12, object.getUid(), Types.OTHER);
//                    ps.setString(13, object.getFirstName());
//                    ps.setString(14, object.getLastName());
//                    ps.setString(15, object.getDesignation());
//                    ps.setString(16, object.getPhoneNumber());
//                    ps.setString(17, object.getGender());
//                    ps.addBatch();
//                    if ((counter + 1) % batchSize == 0 || (counter + 1) == managerList.size()) {
//                        ps.executeBatch();
//                        ps.clearBatch();
//                    }
//                    counter++;
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//    };
//
//
//    private void upsertCaseManager(List<CaseManager> managerList) {
//        List<CaseManager> dbList = repository.findAll();
//        List<CaseManager> filteredList = new ArrayList<>();
//        for (CaseManager manager : managerList) {
//            Optional<CaseManager> optional = dbList.stream()
//                    .filter(data -> data.getUid().compareTo(manager.getUid()) == 0).findFirst();
//            if (optional.isPresent()) {
//                manager.setId(optional.get().getId());
//            } else {
//                manager.setId(null);
//            }
//            filteredList.add(manager);
//        }
//
//        bulkPersist.jdbcBatchInsert(filteredList, bulkUpsert);
//    }

    static class EntityResultMapper implements ResultSetExtractor<List<CaseManager>> {

        @Override
        public List<CaseManager> extractData(ResultSet rs) throws SQLException, DataAccessException {
            List<CaseManager> managerList = new ArrayList<>();
            while (rs.next()) {
                CaseManager manager = new CaseManager();
                manager.setFirstName(rs.getString("first_name"));
                manager.setLastName(rs.getString("last_name"));
                manager.setDesignation(rs.getString("designation"));
                manager.setGender(rs.getString("gender"));
                manager.setPhoneNumber(rs.getString("phone_number"));
                manager.setCboProjectId(rs.getLong("cbo_project_id"));
                manager.setUid(rs.getObject("uid", UUID.class));
                manager.setArchived(rs.getInt(STR_ARCHIVED));
                manager.setCreatedBy(rs.getString("created_by"));
                manager.setDateCreated(rs.getDate("date_created").toLocalDate().atTime(LocalTime.now()));
                manager.setModifiedBy(rs.getString("modified_by"));
                manager.setDateModified(rs.getDate("date_modified").toLocalDate().atTime(LocalTime.now()));

                managerList.add(manager);
            }

            return managerList;
        }
    }

}
