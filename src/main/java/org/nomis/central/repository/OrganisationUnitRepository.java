package org.nomis.central.repository;

import org.nomis.central.domain.entity.OrganisationUnit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrganisationUnitRepository extends JpaRepository<OrganisationUnit, Long> {

    Optional<OrganisationUnit>findByName(String organizationName);
}
