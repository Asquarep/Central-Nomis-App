package org.nomis.central.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.opencsv.CSVWriter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CboProjectConfigMapper;
import org.nomis.central.domain.dto.CboProjectDTO;
import org.nomis.central.domain.entity.*;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.*;
import org.nomis.central.service.CboProjectService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;


@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class CboProjectServiceImpl implements CboProjectService {
    private static final long LGA_ORG_UNIT_LEVEL_ID = 3L;
    private final CboProjectRepository repository;
    private final CboRepository cboRepository;
    private final DonorRepository donorRepository;
    private final ImplementerRepository implementerRepository;
    private final OrganisationUnitRepository organisationUnitRepository;
//    private final CboProjectMapper cboProjectMapper;
    private final CboProjectLocationRepository cboProjectLocationRepository;
    private final UserServiceImpl userService;
    private final ApplicationUserCboProjectRepository applicationUserCboProjectRepository;
    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;
    private static final String STR_ARCHIVED = "archived";
    private final JdbcTemplate jdbcTemplate;
//    private final ObjectMapper mapper = JsonUtility.getObjectMapperWriter();
//    private final ApplicationProperties applicationProperties;
    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    public CboProject save(CboProject cboProject) {
        repository.findTopByCboIdAndDonorIdAndImplementerIdAndArchivedOrderByIdDesc(cboProject.getCboId(), cboProject.getDonorId(), cboProject.getImplementerId(), UN_ARCHIVED).ifPresent(d -> {
            throw new EntityAlreadyExistException("Cbo Project already exists");
        });
        cboProject.setUid(String.valueOf(UUID.randomUUID()));
        cboProject.setArchived(UN_ARCHIVED);
        cboProject = repository.save(cboProject);

        return cboProject;
    }

    @Override
    public List<CboProject> save(List<CboProject> entities) {
        return null;
    }

    public void saveProjectLocation(CboProjectDTO cboProjectDTO, Long id) {
        List<Long> organisationUnitIds = new ArrayList<>();

        List<CboProjectLocation> cboProjectLocations = new ArrayList<>();
        //Preparing the organisation Unit
        cboProjectDTO.getOrganisationUnitIds().forEach(organisationUnitId -> {
            OrganisationUnit organisationUnit = organisationUnitRepository.findByIdAndArchived(organisationUnitId, UN_ARCHIVED).orElseThrow(() -> new EntityNotFoundException("Org Unit not found"));
            Long organisationUnitLevelId = organisationUnit.getOrganisationUnitLevelByOrganisationUnitLevelId().getId();
            //not a lga
            if (organisationUnitLevelId != LGA_ORG_UNIT_LEVEL_ID) {
                throw new RuntimeException("OrganisationUnit Level must be province/lga");
            } else {
                organisationUnitIds.add(organisationUnitId);
            }
        });
        //setting the organisation unit
        cboProjectDTO.setOrganisationUnitIds(organisationUnitIds);
        cboProjectDTO.getOrganisationUnitIds().forEach(organisationUnitId -> cboProjectLocations.add(
                CboProjectLocation.builder().cboProjectId(id).organisationUnitId(organisationUnitId).archived(UN_ARCHIVED).uid(String.valueOf(UUID.randomUUID())).build())
//                new CboProjectLocation(null, id, organisationUnitId, UN_ARCHIVED, UUID.randomUUID().toString(), null, null))
        );
        cboProjectLocationRepository.saveAll(cboProjectLocations);

    }

    public Optional<CboProject> findById(Long id) {
        Optional<CboProject> cboProject = repository.findByIdAndArchived(id, UN_ARCHIVED);

        return Optional.of(transformCboProjectObject(cboProject.get()));
    }

    public Optional<CboProject> findByCboIdAndDonorIdAndImplementerIdAndArchived(Long cboId, Long donorId, Long implementerId, int archived) {
        Optional<CboProject> cboProject = repository.findByCboIdAndDonorIdAndImplementerIdAndArchived(cboId, donorId, implementerId, UN_ARCHIVED);

        return cboProject;
    }

    public CboProject update(CboProject cboProject, Long id) {
        Optional<CboProject> optional = repository.findByIdAndArchived(id, UN_ARCHIVED);
        if (optional.isPresent()) {
            cboProject.setId(id);
            cboProject.setUid(optional.get().getUid());
//            cboProject.setArchived(UN_ARCHIVED);
            return repository.save(cboProject);
        }
        return null;
    }

    public void updateProjectLocation(CboProjectDTO cboProjectDTO, Long id) {

        List<CboProjectLocation> cboProjectLocations = new ArrayList<>();

        cboProjectLocationRepository.deleteByCboProjectId(id);
        cboProjectDTO.getOrganisationUnitIds().forEach(organisationUnitId -> {
            organisationUnitRepository.findByIdAndArchived(organisationUnitId, UN_ARCHIVED).ifPresent(organisationUnit -> {
                if (organisationUnit.getOrganisationUnitLevelId() != LGA_ORG_UNIT_LEVEL_ID) {
                    throw new RuntimeException("OrganisationUnitLevel must be province/lga");
                }
            });
            cboProjectLocations.add(
                    CboProjectLocation.builder().cboProjectId(id).organisationUnitId(organisationUnitId).archived(UN_ARCHIVED).uid(String.valueOf(UUID.randomUUID())).build()
//                    new CboProjectLocation(null, id, organisationUnitId, UN_ARCHIVED, UUID.randomUUID().toString(), null, null)
            );
        });
       cboProjectLocationRepository.saveAll(cboProjectLocations);
    }


    public void deleteById(Long id) {
        CboProject cboProject = repository.findByIdAndArchived(id, UN_ARCHIVED).orElseThrow(() -> new EntityNotFoundException("Cbo project not found"));
        List<CboProjectLocation> cboProjectLocation = (List<CboProjectLocation>) cboProject.getCboProjectLocations();
//        if (!cboProject.getEncountersById().isEmpty() || !cboProject.getFormData().isEmpty() || !cboProject.getHouseholdMembersById().isEmpty() || !cboProject.getHouseholdMigrationsById().isEmpty() || !cboProject.getHouseholds().isEmpty()) {
//            throw new EntityAlreadyExistException(CboProject.class, "cboProject already in use", "check encounter or formData or householdMember or householdMigration or household");
//        }
        cboProjectLocationRepository.deleteAll(cboProjectLocation);
        repository.delete(cboProject);
    }

    public void deleteById(String id) {
        CboProject cboProject = repository.findByUidAndArchived(id, UN_ARCHIVED).orElseThrow(() -> new EntityNotFoundException("Cbo project not found"));
        List<CboProjectLocation> cboProjectLocation = (List<CboProjectLocation>) cboProject.getCboProjectLocations();
//        if (!cboProject.getEncountersById().isEmpty() || !cboProject.getFormData().isEmpty() || !cboProject.getHouseholdMembersById().isEmpty() || !cboProject.getHouseholdMigrationsById().isEmpty() || !cboProject.getHouseholds().isEmpty()) {
//            throw new EntityAlreadyExistException(CboProject.class, "cboProject already in use", "check encounter or formData or householdMember or householdMigration or household");
//        }
        cboProjectLocationRepository.deleteAll(cboProjectLocation);
        repository.delete(cboProject);
    }

    public Page<CboProject> getCboProjects(Long cboId, Long donorId, Long implementerId, Pageable pageable) {

        List<Long> cboIds = getIds(cboId);
        List<Long> donorIds = getIds(donorId);
        List<Long> implementerIds = getIds(implementerId);
        if (cboIds.isEmpty()) {
            cboIds = cboRepository.findAllId();
        }
        if (donorIds.isEmpty()) {
            donorIds = donorRepository.findAllId();
        }
        if (implementerIds.isEmpty()) {
            implementerIds = implementerRepository.findAllId();
        }
        return repository.findAllCboProjects(cboIds, donorIds, implementerIds, pageable);
    }

    public void switchCboProject(Long id) {
        if (cboProjectLocationRepository.findAllById(id).isEmpty()) {
            new EntityNotFoundException("CboProject Not found");
        }
        User user = userService.getCurrentLoggedInUser();
        Long userId = user.getId();
        applicationUserCboProjectRepository.findByApplicationUserIdAndCboProjectId(userId, id).orElseThrow(() -> new EntityNotFoundException("User & Cbo Project does not match"));
        user.setCurrentCboProjectId(id);
        userRepository.save(user);

    }

    @Override
    public Optional<CboProject> findById(UUID uid) {
        return Optional.empty();
    }

    public List<CboProject> findAll() {
        return repository.findAllByArchived(UN_ARCHIVED);
    }

    public Page<CboProject> findAll(Pageable pageable) {

        User currentLoggedInUser = userService.getCurrentLoggedInUser();

        Set<String> permissions = currentLoggedInUser.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .filter(permission -> permission.getArchived() == 0)
                .map(Permission::getName)
                .collect(Collectors.toSet());

        if (permissions.contains("admin_read") || permissions.contains("all_permission")) {
            return repository.findAllByArchived(UN_ARCHIVED, pageable);
        }else {
            return repository.findByUserIdAndArchived(currentLoggedInUser.getId(), UN_ARCHIVED, pageable);
        }

    }


    public CboProject getCboProjectByUid(String uid) {
        return repository.findByUid(uid)
                .orElseThrow(() -> new EntityNotFoundException("CboProject not found for UID: " + uid ));
    }



    public List<String> getCboProjectsByImplementerId(Long ipId){


        List<String> cboProjectIds = repository.findByImplementerId(ipId)
                .stream()
                .map(CboProject::getUid)
                .collect(Collectors.toList());

        if (cboProjectIds.isEmpty()){
            throw new EntityNotFoundException("cbo projects not found by uuid " +  ipId);
        }
        return  cboProjectIds;
    }


    public List<CboProject> getCboProjectsByUser() {
        User currentLoggedInUser = userService.getCurrentLoggedInUser();
        Long currentCboProjectId = currentLoggedInUser.getCurrentCboProjectId();

        if (currentCboProjectId == null) {
            // Handle the case where no CBO project is associated with the current user
            return new ArrayList<>();
        }

        List<Long> cboProjectIds = currentLoggedInUser.getApplicationUserCboProjectsById()
                .stream()
                .map(ApplicationUserCboProject::getCboProjectId)
                .collect(Collectors.toList());

        log.info("Current logged in user: {}", currentLoggedInUser.getUserName());
        log.info("Associated CBO Project IDs: {}", cboProjectIds);

        return repository.findAllById(cboProjectIds);
    }


    public List<Long> getCboProjectIdsByUser() {
        User currentLoggedInUser = userService.getCurrentLoggedInUser();
        log.info("Current logged-in user: {}", currentLoggedInUser.getUserName());

        // Retrieve the CBO projects associated with the user and map them to their IDs
        return currentLoggedInUser.getApplicationUserCboProjectsById().stream()
                .map(applicationUserCboProject -> applicationUserCboProject.getCboProjectByCboProjectId().getId())
                .collect(Collectors.toList());
    }





    @Override
    public void exportCboProjectsToJson(OutputStream outputStream) {
        log.info("Exporting application code sets to json");

        User currentLoggedInUser = userService.getCurrentLoggedInUser();

        Set<String> permissions = currentLoggedInUser.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .filter(permission -> permission.getArchived() == 0)
                .map(Permission::getName)
                .collect(Collectors.toSet());

        List<CboProject> projects;
        if (permissions.contains("admin_read") || permissions.contains("all_permission")) {

            projects = repository.findAllByArchived(UN_ARCHIVED);
        } else {

            projects = repository.findByUserIdAndArchivedStatus(currentLoggedInUser.getId(), UN_ARCHIVED);
        }

        // Map CboProject entities to CboProjectConfigMapper DTOs
        List<CboProjectConfigMapper> dtoList = projects.stream()
                .map(project -> new CboProjectConfigMapper(project.getDescription(), project.getUid()))
                .collect(Collectors.toList());


        ObjectMapper objectMapper = new ObjectMapper();

        try (OutputStreamWriter writer = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8)) {
            objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
            objectMapper.writeValue(writer,dtoList);
            outputStream.close();

        } catch (Exception e) {

            log.error("Error occurred while writing file: {}", e.getMessage());
        }
    }





    public List<CboProjectDTO> getCboProjectsFromPage(Page<CboProject> page) {
        List<CboProject> cboProjectList = new ArrayList<>();
        page.getContent().forEach(cboProject -> cboProjectList.add(this.transformCboProjectObject(cboProject)));
        return cboProjectList.stream().map(
                CboProjectDTO::fromEntity
        ).collect(Collectors.toList());
    }

    private CboProject transformCboProjectObject(CboProject cboProject) {
        String cboName = cboRepository.findById(cboProject.getCboId()).get().getName();
        String donorName = donorRepository.findById(cboProject.getDonorId()).get().getName();
        String implementerName = implementerRepository.findById(cboProject.getImplementerId()).get().getName();
        List<Object> orgObject = new ArrayList<>();
        cboProject.getCboProjectLocations().forEach(cboProjectLocation -> {
            if (cboProjectLocation.getArchived() == UN_ARCHIVED) {
                OrganisationUnit organisationUnit = cboProjectLocation.getOrganisationUnitByOrganisationUnitId();
                OrganisationUnit parentOrgUnit = organisationUnitRepository.findByIdAndArchived(organisationUnit.getParentOrganisationUnitId(), UN_ARCHIVED).get();
                HashMap<String, String> map = new HashMap<>();
                map.put("id", String.valueOf(organisationUnit.getId()));
                map.put("Name", organisationUnit.getName());
                map.put("State", parentOrgUnit.getName());
                map.put("cboProjectLocationId", String.valueOf(cboProjectLocation.getId()));
                orgObject.add(map);
            }
        });
        cboProject.setOrganisationUnits(orgObject);
        cboProject.setCboName(cboName);
        cboProject.setDonorName(donorName);
        cboProject.setImplementerName(implementerName);
        return cboProject;
    }

    private List<Long> getIds(Long id) {
        List<Long> ids = new ArrayList<>();
        if (id != null && id != 0) {
            ids.add(id);
        }
        return ids;
    }

    /*@Override
    public void exportCboProject() throws IOException {
        List<CboProject> cboProjectList = repository.findAll();
        String jsonFilePath = ConstantUtility.EXPORT_BASE_DIR + ConstantUtility.CBO_PROJECT_EXPORT_FILENAME;
        String jsonObject = mapper.writeValueAsString(cboProjectList);
        JsonUtility.writeJsonObjectToFile(jsonObject, jsonFilePath);
    }

    @Override
    public void importCboProjectFromJson(String jsonPath) {
        try (Reader reader = Files.newBufferedReader(Paths.get(jsonPath))){
            ObjectMapper objectMapper = JsonUtility.getObjectMapperWriter();
            List<CboProject> cboProjectList = objectMapper.readValue(reader, new TypeReference<List<CboProject>>() {
            });
            List<CboProject> objectList = new LinkedList<>();
            List<CboProject> dbList = repository.findAll();
            for (CboProject cboProject : cboProjectList) {
                try {
                    Optional<CboProject> optional = dbList.stream()
                            .filter(data -> data.getUid().compareTo(cboProject.getUid()) == 0).findFirst();
                    if (optional.isPresent()) {
                        cboProject.setId(optional.get().getId());
                    } else {
                        cboProject.setId(null);
                    }
                    objectList.add(cboProject);
                } catch (Exception exception) {
                    log.info(exception.getMessage());
                }
            }

            repository.saveAll(objectList);
        } catch (IOException exception) {
            log.error(exception.getMessage());
        }
    }

    @Override
    public String exportCboProjectAsJson() throws JsonProcessingException {
        List<CboProject> cboProjectList = repository.findAll();

        return mapper.writeValueAsString(cboProjectList);
    }

    @Override
    public void exportCboProjectAsJson(String exportDirectory) {
        List<CboProject> cboProjectList = jdbcTemplate.query(FetchQuery.CBO_PROJECT_QUERY, new EntityResultMapper());

        writeCboProject(cboProjectList, exportDirectory);
    }
    private void writeCboProject(List<CboProject> cboProjectList, String exportDirectory) {
        try {
            ObjectMapper objectMapper = JsonUtility.getObjectMapperWriter();
            String temp = exportDirectory + ConstantUtility.CBO_PROJECT_EXPORT_FILENAME;
            File inputFile = new File(temp);
            try (BufferedOutputStream bos = new BufferedOutputStream(Files.newOutputStream(inputFile.toPath()));
                 JsonGenerator jsonGenerator = objectMapper.createGenerator(bos, JsonEncoding.UTF8)) {
                jsonGenerator.useDefaultPrettyPrinter();
                jsonGenerator.writeStartArray();
                for (CboProject cboProject : cboProjectList) {
                    try {
                        buildCboProject(jsonGenerator, cboProject);
                    } catch (org.json.JSONException | IOException e) {
                        log.error("Error generating cbo project JSON: {}", e.getMessage());
                    }
                }
                jsonGenerator.writeEndArray();
            } catch (IOException e) {
                log.error("Error writing cbo project to a JSON file: {}", e.getMessage());
            }
        } catch (Exception e) {
            log.error("Error mapping Cbo Project: {}", e.getMessage());
        }

    }

    private void buildCboProject(JsonGenerator jsonGenerator, CboProject cboProject) throws org.json.JSONException, IOException {
        jsonGenerator.writeStartObject();
        jsonGenerator.writeNumberField("cboId", cboProject.getCboId());
        jsonGenerator.writeNumberField("donorId", cboProject.getDonorId());
        jsonGenerator.writeNumberField("implementerId", cboProject.getImplementerId());
        jsonGenerator.writeNumberField(STR_ARCHIVED, cboProject.getArchived());
        jsonGenerator.writeStringField("description", cboProject.getDescription());
        jsonGenerator.writeStringField("uid", cboProject.getUid().toString());
        jsonGenerator.writeStringField("cboUid", cboProject.getCboUid().toString());
        jsonGenerator.writeStringField("donorUid", cboProject.getDonorUid().toString());
        jsonGenerator.writeStringField("implementerUid", cboProject.getImplementerUid().toString());
        jsonGenerator.writeEndObject();
    }

    static class EntityResultMapper implements ResultSetExtractor<List<CboProject>> {

        @Override
        public List<CboProject> extractData(ResultSet rs) throws SQLException, DataAccessException {
            List<CboProject> cboProjectList = new ArrayList<>();
            while (rs.next()) {
                CboProject cboProject = new CboProject();
                cboProject.setCboId(rs.getLong("cbo_id"));
                cboProject.setDonorId(rs.getLong("donor_id"));
                cboProject.setImplementerId(rs.getLong("implementer_id"));
                cboProject.setArchived(rs.getInt(STR_ARCHIVED));
                cboProject.setDescription(rs.getString("description"));
                cboProject.setUid(rs.getObject("uid", UUID.class));
                cboProject.setCboUid(rs.getObject("cbo_uid", UUID.class));
                cboProject.setDonorUid(rs.getObject("donor_uid", UUID.class));
                cboProject.setImplementerUid(rs.getObject("implementer_uid", UUID.class));

                cboProjectList.add(cboProject);
            }

            return cboProjectList;
        }
    }

*/
}
