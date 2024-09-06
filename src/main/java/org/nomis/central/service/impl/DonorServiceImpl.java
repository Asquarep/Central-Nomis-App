package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.nomis.central.domain.dto.DonorDTO;
import org.nomis.central.domain.dto.ImplementerDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.Donor;
import org.nomis.central.domain.entity.Implementer;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.DonorRepository;
import org.nomis.central.service.DonorService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class DonorServiceImpl implements DonorService {
    private final DonorRepository repository;
    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    @Override
    @Transactional(readOnly = true)
    public List<Donor> findAll() {
        return repository.findAllByArchivedOrderByIdDesc(UN_ARCHIVED);
    }

    @Override
    public Page<Donor> findAll(Pageable pageable) {
        Page<Donor> entityPage = repository.findAllByArchivedOrderByIdDesc(UN_ARCHIVED, pageable);
        List<Donor> entities = entityPage.getContent();

        return new PageImpl<>(entities, pageable, entityPage.getTotalElements());
    }

    @Override
    public Donor save(Donor entity) {
        boolean nameExists = repository.nameExists(entity.getName());
        if (nameExists) {
            throw new EntityAlreadyExistException("Donor already exixts");
        }
        if (StringUtils.isBlank(entity.getCode())) {
            entity.setCode(UUID.randomUUID().toString());
        }
        if (entity.getUid() == null) {
            entity.setUid(String.valueOf(UUID.randomUUID()));
        }
        entity.setArchived(UN_ARCHIVED);

        return repository.save(entity);
    }

    @Override
    public List<Donor> save(List<Donor> entities) {
        Set<Donor> donors = new HashSet<>();
        entities.forEach(entity -> {
            boolean nameExists = repository.nameExists(entity.getName());
            if (!nameExists) {
                if (StringUtils.isBlank(entity.getCode())) {
                    entity.setCode(UUID.randomUUID().toString());
                }
                entity.setArchived(UN_ARCHIVED);
                donors.add(entity);
            }
        });

        return repository.saveAll(donors);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Donor> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Donor update(Donor entity, Long id) {

        Optional<Donor> optional = findById(id);

        if (optional.isPresent()) {
            log.info("saved: {}", entity.toString());
            entity.setArchived(UN_ARCHIVED);
            Donor donorFound = optional.get();
            entity.setId(donorFound.getId());
            entity.setUid(donorFound.getUid());
            Donor saved = repository.save(entity);
            log.info("saved: {}", saved.toString());
            return saved;
        }
        throw new EntityNotFoundException("Donor not found by id "+id);
    }

    @Override
    public void deleteById(Long id) {
        Optional<Donor> donor = repository.findById(id);
        if (donor.isPresent()) {
            Donor updateDonor = donor.get();
            updateDonor.setArchived(ARCHIVED);
            repository.save(updateDonor);
        }
    }

    public Optional<Donor> findByNameAndArchived(String name){
        return repository.findByNameAndArchived(name, UN_ARCHIVED);
    }


    @Override
    public PageDTO getPageQueryDonor(Pageable pageable) {
        Page<Donor> donorPage = findAllPermissions(pageable);
        return PaginationUtil.generatePagination(donorPage, getPermissionsFromPage(donorPage));
    }



    private Page<Donor> findAllPermissions(Pageable pageable) {
        Page<Donor> donorPage = repository.findAll(pageable);
        if (donorPage.isEmpty()) {
            throw new EntityNotFoundException("No donor found");
        }
        return donorPage;

    }

    public List<DonorDTO> getPermissionsFromPage(Page<Donor> page) {
        return page.getContent().stream()
                .map(this::mapToImplementerDto)
                .collect(Collectors.toList());
    }

    private DonorDTO mapToImplementerDto(Donor donor) {
        DonorDTO donorDto = new DonorDTO();
        BeanUtils.copyProperties(donor, donorDto);
        return donorDto;
    }



}
