package org.nomis.central.service;

import org.nomis.central.domain.dto.DonorDTO;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.entity.Donor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface DonorService  extends GenericService<Donor, Long>{

    PageDTO getPageQueryDonor(Pageable pageable);
}
