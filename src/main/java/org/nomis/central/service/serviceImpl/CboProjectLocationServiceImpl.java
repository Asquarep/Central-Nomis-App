package org.nomis.central.service.serviceImpl;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CboProjectLocationDTO;
import org.nomis.central.domain.entity.CboProjectLocation;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.domain.entity.User;
import org.nomis.central.repository.CboProjectLocationRepository;
import org.nomis.central.repository.CboProjectRepository;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.nomis.central.service.CboProjectLocationService;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class CboProjectLocationServiceImpl implements CboProjectLocationService {
    private static final int LGA_ORG_UNIT_LEVEL = 3;
    private final CboProjectLocationRepository repository;
    private final CboProjectRepository cboProjectRepository;
    private final OrganisationUnitRepository organisationUnitRepository;
    private final UserServiceImpl userService;
//    private final CboProjectLocationMapper cboProjectLocationMapper;
    private static final String STR_ARCHIVED = "archived";
    private final JdbcTemplate jdbcTemplate;
//    private final ObjectMapper mapper = JsonUtility.getObjectMapperWriter();
//    private final ApplicationProperties applicationProperties;
    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    public List<OrganisationUnit> getOrganisationUnitByCboProjectId() {
        List<OrganisationUnit> organisationUnitList = new ArrayList<>();
        Optional<User> user = Optional.ofNullable(userService.getCurrentLoggedInUser());
        if (user.isPresent()) {
            Long cboProjectId = user.get().getCurrentCboProjectId();
            organisationUnitList = organisationUnitRepository.findAllByCboProjectId(cboProjectId);
        }
        return organisationUnitList;
    }

    public List<OrganisationUnit> getState() {
        List<OrganisationUnit> organisationUnitList = new ArrayList<>();
        Optional<User> user = Optional.ofNullable(userService.getCurrentLoggedInUser());
        if (user.isPresent()) {
            Long cboProjectId = user.get().getCurrentCboProjectId();
            organisationUnitList = organisationUnitRepository.findStateByCboProjectId(cboProjectId);
        }
        return organisationUnitList;
    }

    public List<OrganisationUnit> getLga(Long stateId) {
        List<OrganisationUnit> organisationUnitList = new ArrayList<>();
        Optional<User> user = Optional.ofNullable(userService.getCurrentLoggedInUser());
        if (user.isPresent()) {
            Long cboProjectId = user.get().getCurrentCboProjectId();
            organisationUnitList = organisationUnitRepository.findLgaByStateIdAndCboProjectId(stateId, cboProjectId);
        }
        return organisationUnitList;
    }

    public List<CboProjectLocation> updateCboProjectLocation(List<CboProjectLocationDTO> cboProjectLocationDTOS) {
        List<CboProjectLocation> newCboProjectLocations = new ArrayList<>();
        Long cboProjectId = null;
        for (CboProjectLocationDTO cboProjectLocationDTO : cboProjectLocationDTOS) {
            if (cboProjectLocationDTO.getOrganisationUnitId() == null || cboProjectLocationDTO.getCboProjectId() == null) {
                throw new RuntimeException("organisationUnitId or cboProjectId not available ");
            }
            organisationUnitRepository.findByIdAndArchived(cboProjectLocationDTO.getOrganisationUnitId(), UN_ARCHIVED).ifPresent(organisationUnit -> {
                if (organisationUnit.getOrganisationUnitLevelId() != LGA_ORG_UNIT_LEVEL) {
                    throw new RuntimeException("OrganisationUnitLevel not LGA");
                }
            });
            cboProjectId = cboProjectLocationDTO.getCboProjectId();
            newCboProjectLocations.add(CboProjectLocation.fromDto(cboProjectLocationDTO));
        }
        List<CboProjectLocation> formerCboProjectLocations = repository.findAllByCboProjectIdOrderByIdDesc(cboProjectId);
        repository.deleteAll(formerCboProjectLocations);
        return repository.saveAll(newCboProjectLocations);
    }

    public void save(CboProjectLocation cboProjectLocation) {

        repository.save(cboProjectLocation);
    }

   /* @Override
    public void exportCboProjectLocation() throws IOException {
        List<CboProjectLocation> cboProjectLocationList = repository.findAll();
        String jsonFilePath =  ConstantUtility.EXPORT_BASE_DIR + ConstantUtility.CBO_PROJECT_LOCATION_FILENAME;
        String jsonObject = mapper.writeValueAsString(cboProjectLocationList);
        JsonUtility.writeJsonObjectToFile(jsonObject, jsonFilePath);
    }

    @Override
    public void importCboProjectLocationFromJson(String jsonPath) {
        try (Reader reader = Files.newBufferedReader(Paths.get(jsonPath))){
            ObjectMapper objectMapper = JsonUtility.getObjectMapperWriter();
            List<CboProjectLocation> cboProjectLocationList = objectMapper.readValue(reader, new TypeReference<List<CboProjectLocation>>() {
            });
            List<CboProjectLocation> objectList = new LinkedList<>();
            List<CboProjectLocation> dbList = repository.findAll();
            for (CboProjectLocation cboProjectLocation : cboProjectLocationList) {
                try {
                    Long totalCboProjects = (long) (cboProjectRepository.findAll().size());
                    Optional<CboProjectLocation> optional = dbList.stream()
                            .filter(data -> data.getUid().compareTo(cboProjectLocation.getUid()) == 0)
                            .filter(data -> data.getCboProjectId().compareTo(totalCboProjects) == 0)
                             .findFirst();
                    if (optional.isPresent()) {
                        cboProjectLocation.setId(optional.get().getId());
                     } else {
                        cboProjectLocation.setId(null);
                        cboProjectLocation.setCboProjectId(totalCboProjects);
                    }
                    objectList.add(cboProjectLocation);
                } catch (Exception exception) {
                    String err = exception.getMessage();
                    log.info(exception.getMessage());
                }
            }

            repository.saveAll(objectList);
        } catch (IOException exception) {
            log.error(exception.getMessage());
        }
    }

    @Override
    public String exportCboProjectLocationAsJson() throws JsonProcessingException {
        List<CboProjectLocation> cboProjectLocationList = repository.findAll();

        return mapper.writeValueAsString(cboProjectLocationList);
    }


    @Override
    public void exportCboProjectLocationAsJson(String exportDirectory) {
        List<CboProjectLocation> cboProjectLocationList = jdbcTemplate.query(FetchQuery.CBO_PROJECT_LOCATION_QUERY, new EntityResultMapper());

        writeCboProjectLocation(cboProjectLocationList, exportDirectory);
    }
    private void writeCboProjectLocation(List<CboProjectLocation> cboProjectLocationList, String exportDirectory) {
        try {
            ObjectMapper objectMapper = JsonUtility.getObjectMapperWriter();
            String temp = exportDirectory + ConstantUtility.CBO_PROJECT_LOCATION_FILENAME;
            File inputFile = new File(temp);
            try (BufferedOutputStream bos = new BufferedOutputStream(Files.newOutputStream(inputFile.toPath()));
                 JsonGenerator jsonGenerator = objectMapper.createGenerator(bos, JsonEncoding.UTF8)) {
                jsonGenerator.useDefaultPrettyPrinter();
                jsonGenerator.writeStartArray();
                for (CboProjectLocation cboProjectLocation : cboProjectLocationList) {
                    try {
                        buildCboProjectLocation(jsonGenerator, cboProjectLocation);
                    } catch (org.json.JSONException | IOException e) {
                        log.error("Error generating cbo project locations JSON: {}", e.getMessage());
                    }
                }
                jsonGenerator.writeEndArray();
            } catch (IOException e) {
                log.error("Error writing cbo project locations to a JSON file: {}", e.getMessage());
            }
        } catch (Exception e) {
            log.error("Error mapping Cbo: {}", e.getMessage());
        }

    }

    private void buildCboProjectLocation(JsonGenerator jsonGenerator, CboProjectLocation cboProjectLocation) throws org.json.JSONException, IOException {
        jsonGenerator.writeStartObject();
        jsonGenerator.writeNumberField("cboProjectId", cboProjectLocation.getCboProjectId());
        jsonGenerator.writeNumberField("organisationUnitId", cboProjectLocation.getOrganisationUnitId());
        jsonGenerator.writeNumberField(STR_ARCHIVED, cboProjectLocation.getArchived());
        jsonGenerator.writeStringField("uid", cboProjectLocation.getUid().toString());

        String cboProjectUid = null;
        try{cboProjectUid=cboProjectLocation.getCboProjectUid().toString();}
        catch (Exception ignored){};
        jsonGenerator.writeStringField("cboProjectUid", cboProjectUid);

        String organisationUnitUid = null;
        try{organisationUnitUid=cboProjectLocation.getOrganisationUnitUid().toString();}
        catch (Exception ignored){};
        jsonGenerator.writeStringField("organisationUnitUid", organisationUnitUid);

        jsonGenerator.writeEndObject();
    }

    static class EntityResultMapper implements ResultSetExtractor<List<CboProjectLocation>> {

        @Override
        public List<CboProjectLocation> extractData(ResultSet rs) throws SQLException, DataAccessException {
            List<CboProjectLocation> cboProjectLocationList = new ArrayList<>();
            while (rs.next()) {
                CboProjectLocation cboProjectLocation = new CboProjectLocation();
                cboProjectLocation.setCboProjectId(rs.getLong("cbo_project_id"));
                cboProjectLocation.setOrganisationUnitId(rs.getLong("organisation_unit_id"));
                cboProjectLocation.setArchived(rs.getInt(STR_ARCHIVED));
                cboProjectLocation.setUid(rs.getObject("uid", UUID.class));
                cboProjectLocation.setCboProjectUid(rs.getObject("cbo_project_uid", UUID.class));
                cboProjectLocation.setOrganisationUnitUid(rs.getObject("organisation_unit_uid", UUID.class));

                cboProjectLocationList.add(cboProjectLocation);
            }

            return cboProjectLocationList;
        }
    }
*/
}
