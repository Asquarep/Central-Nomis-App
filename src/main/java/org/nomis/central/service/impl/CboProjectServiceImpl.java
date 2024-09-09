package org.nomis.central.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.opencsv.CSVWriter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CboProjectConfigMapper;
import org.nomis.central.domain.dto.CboProjectDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.*;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.exception.IllegalTypeException;
import org.nomis.central.repository.*;
import org.nomis.central.service.CboProjectService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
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
    public static final String CBO_PROJECT_NOT_FOUND = "Cbo project not found";
    private final CboProjectRepository repository;
    private final CboRepository cboRepository;
    private final DonorRepository donorRepository;
    private final ImplementerRepository implementerRepository;
    private final OrganisationUnitRepository organisationUnitRepository;
    private final CboProjectLocationRepository cboProjectLocationRepository;
    private final UserServiceImpl userService;
    private final ApplicationUserCboProjectRepository applicationUserCboProjectRepository;
    private final UserRepository userRepository;
    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    public CboProject save(CboProject cboProject) {

        Optional<CboProject> cboProject1 = repository.findTopByCboIdAndDonorIdAndImplementerIdAndArchivedOrderByIdDesc(cboProject.getCboId(),
                cboProject.getDonorId(),
                cboProject.getImplementerId(), UN_ARCHIVED);

        if(cboProject1.isPresent()){
            throw new EntityAlreadyExistException("Cbo Project already exists");
        }

        cboProject.setUid(UUID.randomUUID().toString());
        CboProject saveCboProject = repository.save(cboProject);

        log.info("getCboByCboId : {}", saveCboProject.getCboByCboId());
        log.info("cbo project saved successfully: {}", saveCboProject);


        return saveCboProject;
    }



//    public CboProject createCboProject(CboProjectDTO cboProjectDto) {
//
//        Optional<CboProject> existingCboProject = repository
//                .findTopByCboIdAndDonorIdAndImplementerIdAndArchivedOrderByIdDesc(cboProjectDto.getCboId(),
//                cboProjectDto.getDonorId(),
//                cboProjectDto.getImplementerId(), UN_ARCHIVED);
//
//        if(existingCboProject.isPresent()){
//            throw new EntityAlreadyExistException("Cbo Project already exists");
//        }
//        CboProject cboProject = mapToCboProject(cboProjectDto);
//
//        CboProject saveCboProject = repository.save(cboProject);
//        log.info("saved to db: {}", saveCboProject);
//
//        return saveCboProject;
//    }


    @Override
    public List<CboProject> save(List<CboProject> entities) {
        return entities;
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
                throw new IllegalTypeException("OrganisationUnit Level must be province/lga");
            } else {
                organisationUnitIds.add(organisationUnitId);
            }
        });
        //setting the organisation unit
        cboProjectDTO.setOrganisationUnitIds(organisationUnitIds);
        cboProjectDTO.getOrganisationUnitIds().forEach(organisationUnitId -> cboProjectLocations.add(
                CboProjectLocation.builder().cboProjectId(id).organisationUnitId(organisationUnitId).archived(UN_ARCHIVED).uid(String.valueOf(UUID.randomUUID())).build())
        );
        cboProjectLocationRepository.saveAll(cboProjectLocations);

    }

    public Optional<CboProject> findById(Long id) {
        return Optional.of(transformCboProjectObject(getCboById(id)));
    }

    public CboProject getCboById(Long id){
        return repository
                .findByIdAndArchived(id, UN_ARCHIVED)
                .orElseThrow(() -> new EntityNotFoundException(CBO_PROJECT_NOT_FOUND));
    }

    public Optional<CboProject> findByCboIdAndDonorIdAndImplementerIdAndArchived(Long cboId, Long donorId, Long implementerId) {
        return repository
                .findByCboIdAndDonorIdAndImplementerIdAndArchived(cboId, donorId, implementerId, UN_ARCHIVED);
    }

    public CboProject update(CboProject cboProject, Long id) {
        Optional<CboProject> optional = repository.findByIdAndArchived(id, UN_ARCHIVED);
        if (optional.isPresent()) {
            cboProject.setId(id);
            cboProject.setUid(optional.get().getUid());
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
                    throw new IllegalTypeException("OrganisationUnitLevel must be province/lga");
                }
            });
            cboProjectLocations.add(
                    CboProjectLocation.builder().cboProjectId(id).organisationUnitId(organisationUnitId).archived(UN_ARCHIVED).uid(String.valueOf(UUID.randomUUID())).build()
            );
        });
       cboProjectLocationRepository.saveAll(cboProjectLocations);
    }


    public void deleteById(Long id) {
        CboProject cboProject = getCboById(id);
        List<CboProjectLocation> cboProjectLocation = (List<CboProjectLocation>) cboProject.getCboProjectLocations();
        cboProjectLocationRepository.deleteAll(cboProjectLocation);
        repository.delete(cboProject);
    }

    public void deleteById(String id) {
        CboProject cboProject = getCboById(Long.getLong(id));
        List<CboProjectLocation> cboProjectLocation = (List<CboProjectLocation>) cboProject.getCboProjectLocations();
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
            throw new EntityNotFoundException("CboProject Not found");
        }
        User user = userService.getCurrentLoggedInUser();
        Long userId = user.getId();
        if(!applicationUserCboProjectRepository.findByApplicationUserIdAndCboProjectId(userId, id).isPresent()){
            throw new EntityNotFoundException("User & Cbo Project does not match");
        }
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
                .toList();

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
                .toList();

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
                .toList();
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
                .toList();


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
        return page.getContent().stream()
                .map(CboProjectDTO::fromEntity).toList();
//                .map(this::mapToCboProjectDTO).toList();
    }

    public CboProjectDTO mapToCboProjectDTO(CboProject cboProject){
        CboProjectDTO cboProjectDTO = new CboProjectDTO();
        cboProject.setCboName(cboProject.getCboByCboId().getName());
        cboProject.setDonorName(cboProject.getDonorByDonorId().getName());
        cboProject.setImplementerName(cboProject.getImplementerByImplementerId().getName());
        BeanUtils.copyProperties(cboProject, cboProjectDTO);
        return cboProjectDTO;
    }




    private CboProject transformCboProjectObject(CboProject cboProject) {
        String cboName = cboProject.getCboByCboId().getName();
        String donorName = cboProject.getDonorByDonorId().getName();
        String implementerName = cboProject.getImplementerByImplementerId().getName();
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

    public PageDTO getPageQuery(Pageable pageable){
        Page<CboProject> cboProjectPage = findAll(pageable);
        return PaginationUtil.generatePagination(cboProjectPage, getCboProjectsFromPage(cboProjectPage));
    }
}
