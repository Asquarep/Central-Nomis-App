package org.nomis.central.service;

import org.nomis.central.domain.entity.Donor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface DonorService  extends GenericService<Donor, Long>{
    Optional<Donor> findByNameAndArchived(String name);

}
