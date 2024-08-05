package org.nomis.central.repository;

import org.nomis.central.domain.entity.ApplicationUserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ApplicationUserRoleRepository extends JpaRepository<ApplicationUserRole, Long> {

    void deleteByUserId(long userId);
    void deleteByRoleId(long roleId);
}
