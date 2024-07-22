package org.nomis.central.service.serviceImpl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.entity.Cbo;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.CboRepository;
import org.nomis.central.service.CboService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;


@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class CboServiceImpl implements CboService {
    private final CboRepository repository;
//    private final ObjectMapper mapper = JsonUtility.getObjectMapperWriter();
//    private final ApplicationProperties applicationProperties;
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

        return (List<Cbo>) repository.saveAll(cbos);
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

//    @Override
//    public void exportCbo() throws IOException {
//        List<Cbo> cboList = repository.findAll();
//        String jsonFilePath = ConstantUtility.EXPORT_BASE_DIR + ConstantUtility.CBO_EXPORT_FILENAME;
//        String jsonObject = mapper.writeValueAsString(cboList);
//        JsonUtility.writeJsonObjectToFile(jsonObject, jsonFilePath);
//    }

//    @Override
//    public void importCboFromJson(String jsonPath) {
//       try (Reader reader = Files.newBufferedReader(Paths.get(jsonPath))){
//           List<Cbo> cboList = mapper.readValue(reader, new TypeReference<List<Cbo>>() {
//           });
//           List<Cbo> objectList = new LinkedList<>();
//           List<Cbo> dbList = repository.findAll();
//           for (Cbo cbo : cboList) {
//               try {
//                   Optional<Cbo> optional = dbList.stream()
//                           .filter(data -> data.getUid().compareTo(cbo.getUid()) == 0).findFirst();
//                   if (optional.isPresent()) {
//                       cbo.setId(optional.get().getId());
//                   } else {
//                       cbo.setId(null);
//                   }
//                   objectList.add(cbo);
//               } catch (Exception exception) {
//                   log.info(exception.getMessage());
//               }
//           }
//
//           repository.saveAll(objectList);
//       } catch (IOException exception) {
//           log.error(exception.getMessage());
//       }
//    }

//    @Override
//    public String exportCboAsJson() throws JsonProcessingException {
//        List<Cbo> cboList = repository.findAll();
//
//        return mapper.writeValueAsString(cboList);
//    }

}
