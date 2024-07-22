package org.nomis.central.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.dto.ImplementerDTO;
import org.nomis.central.domain.entity.Implementer;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.ImplementerRepository;
import org.nomis.central.service.ImplementerService;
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
public class ImplementerServiceImpl implements ImplementerService {

    private final ImplementerRepository implementerRepository;

    public static final int UN_ARCHIVED = 0;
    public static final int ARCHIVED = 1;

    @Override
    public List<ImplementerDTO> getAllImplementers() {
        return implementerRepository.findAll().stream()
                .map(each -> ImplementerDTO.fromEntity(each)).collect(Collectors.toList());
    }

    @Override
    public Implementer save(Implementer implementer) {
        implementerRepository.findByNameAndArchived(implementer.getName(), UN_ARCHIVED).ifPresent(partner -> {
            throw new EntityAlreadyExistException("Implementing Partner already exists");
        });
        if (implementer.getCode() == null) {
            implementer.setCode(UUID.randomUUID().toString());
        }
        if (implementer.getUid() == null) {
            implementer.setUid(String.valueOf(UUID.randomUUID()));
        }
        implementer.setArchived(UN_ARCHIVED);

        return implementerRepository.save(implementer);
    }

    @Override
    public List<Implementer> save(List<Implementer> implementerList) {
        Set<Implementer> implementers = new HashSet<>();
        implementerList.forEach(data -> {
            boolean nameExist = implementerRepository.nameExists(data.getName());
            if (!nameExist){
                implementers.add(data);
            } else {
                data.setArchived(UN_ARCHIVED);
                implementers.add(data);
            }
        });

        return implementerRepository.saveAll(implementers);
    }

    @Override
    public ImplementerDTO getImplementer(Long id) {
        Implementer implementer = implementerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Implementing partner not found"));
        return ImplementerDTO.fromEntity(implementer);
    }

    @Override
    public Optional<Implementer> findByNameAndArchived(String name) {
        return implementerRepository.findByNameAndArchived(name, UN_ARCHIVED);
    }

    @Override
    public ImplementerDTO updateImplementer(Long id, ImplementerDTO implementerDTO) {
        Implementer implementer = implementerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Implementing partner not found"));
        implementerDTO.setId(implementer.getId());
        if (implementer.getCode() == null && implementer.getUid() != null) {
            implementer.setCode(String.valueOf(implementer.getUid()));
        }
        Implementer i= Implementer.fromDto(implementerDTO);
        i.setArchived(0);
        implementer = implementerRepository.save(i);
        return ImplementerDTO.fromEntity(implementer);
    }

    @Override
    public void deleteImplementer(Long id) {
        implementerRepository.deleteById(id);
    }

}
