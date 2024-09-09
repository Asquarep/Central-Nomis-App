package org.nomis.central.service;


import org.nomis.central.domain.dto.ImplementerDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.Implementer;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ImplementerService {
    List getAllImplementers();
    Implementer save(Implementer implementer);
    List<Implementer> save(List<Implementer> implementerList);
    ImplementerDTO getImplementer(Long id);
    Optional<Implementer> findByNameAndArchived(String name);
    ImplementerDTO updateImplementer(Long id, ImplementerDTO implementerDTO);
    void deleteImplementer(Long id);
    PageDTO getPageQueryimplementer(Pageable pageable);
}
