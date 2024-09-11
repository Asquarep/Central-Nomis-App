package org.nomis.central.service.impl;

import com.zaxxer.hikari.HikariDataSource;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.mbeans.MBeanUtils;
import org.nomis.central.domain.dto.DonorDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.SchoolDTO;
import org.nomis.central.domain.dto.SyncQueueDto;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.domain.entity.School;
import org.nomis.central.domain.entity.SyncQueue;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.nomis.central.repository.SchoolRepository;
import org.nomis.central.service.SchoolService;
import org.nomis.central.utils.PaginationUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements SchoolService {
    private final SchoolRepository repository;
    private final OrganisationUnitRepository organisationUnitRepository;
    private static final int UNARCHIVED = 0;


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
        return getSchoolDTO(school);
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

    @Override
    public PageDTO getPageQuerySchool(Pageable pageable) {
        Page<School> allSchool = findAllSchool(pageable);
        return PaginationUtil.generatePagination(allSchool, getSchoolFromPage(allSchool));
    }

    private Page<School> findAllSchool(Pageable pageable) {

        Page<School> allSchool = repository.findAll(pageable);
        if (allSchool.isEmpty()) {
            throw new EntityNotFoundException("No school found");
        }
        return allSchool;
    }

    public List<SchoolDTO> getSchoolFromPage(Page<School> page) {
        return page.getContent().stream()
                .map(this::mapToSyncQueueDTO)
                .collect(Collectors.toList());
    }


    private SchoolDTO mapToSyncQueueDTO(School school) {
        SchoolDTO schoolDTO = new SchoolDTO();
        School.fromDTO(schoolDTO);
        return getSchoolDTO(school);

    }

    private SchoolDTO getSchoolDTO(School school) {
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
}
