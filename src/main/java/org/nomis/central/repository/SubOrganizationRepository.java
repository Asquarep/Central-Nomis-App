package org.nomis.central.repository;

import org.nomis.central.entity.Organization;
import org.nomis.central.entity.SubOrganization;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubOrganizationRepository extends JpaRepository<SubOrganization, Long> {

    Optional<SubOrganization> findByName(String organizationName);
}
