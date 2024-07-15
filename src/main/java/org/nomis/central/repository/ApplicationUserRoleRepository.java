package org.nomis.central.repository;

import org.nomis.central.entity.ApplicationUserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ApplicationUserRoleRepository extends JpaRepository<ApplicationUserRole, Long> {
//    @Query(value = "DELETE FROM application_user_role WHERE user_id =:userId", nativeQuery = true)
//    void deleteByUserId(@Param("userId") Long userId);

    void deleteApplicationUserRoleByUserId(long userId);
}
