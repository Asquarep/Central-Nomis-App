package org.nomis.central.repository;

import org.nomis.central.domain.entity.ApplicationUserOrganisationUnit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationUserOrganisationUnitRepository extends JpaRepository<ApplicationUserOrganisationUnit,Long> {
    List<ApplicationUserOrganisationUnit> findByUserId(long id);

    void deleteByUserId(long id);
}
