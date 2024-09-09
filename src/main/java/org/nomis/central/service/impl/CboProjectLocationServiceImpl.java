package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CboProjectLocationDTO;
import org.nomis.central.domain.dto.ConfigFileResponseDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.CboProjectLocation;
import org.nomis.central.domain.entity.ConfigFile;
import org.nomis.central.domain.entity.OrganisationUnit;
import org.nomis.central.domain.entity.User;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.exception.IllegalTypeException;
import org.nomis.central.repository.CboProjectLocationRepository;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.nomis.central.service.CboProjectLocationService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class CboProjectLocationServiceImpl implements CboProjectLocationService {
    private static final int LGA_ORG_UNIT_LEVEL = 3;
    private final CboProjectLocationRepository repository;
    private final OrganisationUnitRepository organisationUnitRepository;
    private final UserServiceImpl userService;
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
                throw new IllegalTypeException("organisationUnitId or cboProjectId not available ");
            }
            organisationUnitRepository.findByIdAndArchived(cboProjectLocationDTO.getOrganisationUnitId(), UN_ARCHIVED).ifPresent(organisationUnit -> {
                if (organisationUnit.getOrganisationUnitLevelId() != LGA_ORG_UNIT_LEVEL) {
                    throw new IllegalTypeException("OrganisationUnitLevel not LGA");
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

    @Override
    public PageDTO pageQueryCboProjectLocation(Pageable pageable) {
        Page<CboProjectLocation> cboProjectLocations = findAllConfigFiles(pageable);
        return PaginationUtil.generatePagination(cboProjectLocations, getConfigFilesFromPage(cboProjectLocations));
    }

    private Page<CboProjectLocation> findAllConfigFiles(Pageable pageable) {
        Page<CboProjectLocation> cboProjectLocations = repository.findAll(pageable);
        if (cboProjectLocations.isEmpty()) {
            throw new EntityNotFoundException("No CboProjectLocation found");
        }
        return cboProjectLocations;

    }

    public List<CboProjectLocationDTO> getConfigFilesFromPage(Page<CboProjectLocation> page) {
        return page.getContent().stream()
                .map(this::mapToCboProjectLocationDTO)
                .collect(Collectors.toList());
    }

    private CboProjectLocationDTO mapToCboProjectLocationDTO(CboProjectLocation cboProjectLocation) {
        CboProjectLocationDTO cboProjectLocationDTO = new CboProjectLocationDTO();
        BeanUtils.copyProperties(cboProjectLocation, cboProjectLocationDTO);
        return cboProjectLocationDTO;
    }
}
