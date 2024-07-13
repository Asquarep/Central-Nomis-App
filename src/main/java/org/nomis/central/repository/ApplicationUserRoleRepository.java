package org.nomis.central.repository;

import org.nomis.central.entity.ApplicationUserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationUserRoleRepository extends JpaRepository<ApplicationUserRole, Long> {
}
