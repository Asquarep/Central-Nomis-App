package org.nomis.central.repository;

import org.nomis.central.domain.entity.ApplicationUserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationUserRoleRepository extends JpaRepository<ApplicationUserRole, Long> {
    void deleteByUserId(long userId);
}
