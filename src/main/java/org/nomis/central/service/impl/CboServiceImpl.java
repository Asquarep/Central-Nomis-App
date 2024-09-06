package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CboDTO;
import org.nomis.central.domain.dto.CboProjectLocationDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.Cbo;
import org.nomis.central.domain.entity.CboProjectLocation;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.CboRepository;
import org.nomis.central.service.CboService;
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
@Slf4j
@RequiredArgsConstructor
public class CboServiceImpl implements CboService {
    private final CboRepository repository;
    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    @Override
    public List<Cbo> findAll() {
        return repository.findAllByArchivedOrderByNameAsc(UN_ARCHIVED);
    }

    @Override
    public Page<Cbo> findAll(Pageable pageable) {
        Page<Cbo> entityPage = repository.findAllByArchivedOrderByNameAsc(UN_ARCHIVED, pageable);

        return new PageImpl<>(entityPage.getContent(), pageable, entityPage.getTotalElements());
    }


    @Override
    public Cbo save(Cbo entity) {
        boolean nameExists = repository.nameExists(entity.getName());
        if (nameExists) {
            throw new EntityAlreadyExistException("Cbo Already Exists");
        }
        if (entity.getCode() == null) {
            entity.setCode(UUID.randomUUID().toString());
        }
        if (entity.getUid() == null) {
            entity.setUid(String.valueOf(UUID.randomUUID()));
        }
        entity.setArchived(UN_ARCHIVED);

        return repository.save(entity);
    }

    @Override
    public List<Cbo> save(List<Cbo> entities) {
        Set<Cbo> cbos = new HashSet<>();
        entities.forEach(data->{
            boolean nameExist = repository.nameExists(data.getName());
            if (!nameExist){
                cbos.add(data);
            } else {
                data.setArchived(UN_ARCHIVED);
                cbos.add(data);
            }
        });
        return repository.saveAll(cbos);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cbo> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Cbo update(Cbo entity, Long id) {
        Cbo cbo = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cbo not found"));
        entity.setId(cbo.getId());
        return repository.save(entity);
    }

    @Override
    public void deleteById(Long id) {
        Optional<Cbo> cbo = repository.findById(id);
        if (cbo.isPresent()) {
            Cbo updateCbo = cbo.get();
            updateCbo.setArchived(ARCHIVED);
            repository.save(updateCbo);
        }
    }

    @Override
    public boolean existByCode(String code) {
        return repository.existsByCode(code);
    }

    public Optional<Cbo> findByNameAndArchived(String name){
        return repository.findByNameAndArchived(name, UN_ARCHIVED);
    }

    @Override
    public PageDTO pageQueryCbo(Pageable pageable) {
        Page<Cbo> cboProjectLocations = findAllCbos(pageable);
        return PaginationUtil.generatePagination(cboProjectLocations, getConfigFilesFromPage(cboProjectLocations));
    }

    private Page<Cbo> findAllCbos(Pageable pageable) {
        Page<Cbo> cbos = repository.findAll(pageable);
        if (cbos.isEmpty()) {
            throw new EntityNotFoundException("No Cbos found");
        }
        return cbos;
    }

    public List<CboDTO> getConfigFilesFromPage(Page<Cbo> page) {
        return page.getContent().stream()
                .map(CboDTO::fromEntity)
                .collect(Collectors.toList());
    }


}
