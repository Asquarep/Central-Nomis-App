package org.nomis.central.service.impl;

import com.zaxxer.hikari.HikariDataSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CaseManagerDTO;
import org.nomis.central.domain.dto.CboDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.CaseManager;
import org.nomis.central.domain.entity.Cbo;
import org.nomis.central.domain.entity.User;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.CaseManagerRepository;
import org.nomis.central.service.CaseManagerService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class CaseManagerServiceImpl implements CaseManagerService {
    private final CaseManagerRepository repository;
    private final UserServiceImpl userService;
    private final JdbcTemplate jdbcTemplate;
    private final HikariDataSource hikariDataSource;
    private static  final String STR_ARCHIVED = "archived";
    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    /**
     *
     * @param entity
     * @return
     */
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

    /**
     *
     * @param entities
     * @return
     */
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

        return repository.saveAll(caseManagers);
    }

    /**
     *
     * @param id
     */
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

    /**
     *
     * @param entity
     * @param id
     * @return
     */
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

    /**
     * 
     * @return
     */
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

    @Override
    public Page<CaseManager> findByDesignation(String designation, Pageable pageable) {

        return repository.findByDesignation(designation, UN_ARCHIVED, pageable);
    }
    @Override
    public Page<CaseManager> findByAnyOfTheDesignations(Pageable pageable) {

        return repository.findByAnyOfTheDesignations(UN_ARCHIVED, pageable);
    }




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


    @Override
    public PageDTO pageQueryCaseManager(Pageable pageable) {
        Page<CaseManager> caseManagers = findAllCaseManagers(pageable);
        return PaginationUtil.generatePagination(caseManagers, getConfigFilesFromPage(caseManagers));
    }


    private Page<CaseManager> findAllCaseManagers(Pageable pageable) {
        Page<CaseManager> caseManagers= repository.findAll(pageable);
        if (caseManagers.isEmpty()) {
            throw new EntityNotFoundException("No Case manager found");
        }
        return caseManagers;
    }

    public List<CaseManagerDTO> getConfigFilesFromPage(Page<CaseManager> page) {
        return page.getContent().stream()
                .map(CaseManagerDTO::fromEntity)
                .collect(Collectors.toList());
    }

    private CaseManagerDTO mapCaseManagerDTO(CaseManager caseManager) {
        CaseManagerDTO caseManagerDTO = new CaseManagerDTO();
        BeanUtils.copyProperties(caseManager, caseManagerDTO);
        return caseManagerDTO;
    }





}
