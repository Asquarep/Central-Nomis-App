package org.nomis.central.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.Cbo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Optional;

@Service
public interface CboService extends GenericService<Cbo, Long> {
    boolean existByCode(String code);
//    Optional<Cbo> findByNameAndArchived(String name);
    Page<Cbo> findAll(Pageable pageable);
   PageDTO pageQueryCbo(Pageable pageable);
//    void exportCbo() throws IOException;
//    void importCboFromJson(String jsonPath);
//    String exportCboAsJson() throws JsonProcessingException;

}
