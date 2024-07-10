package org.nomis.central.repository;

import org.nomis.central.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);

    Optional<Role>findByRoleUuid(String roleUuid);

    @Query(value = "SELECT * FROM role WHERE role_name in (?1) AND archived=0", nativeQuery = true)
    List<Role> findAllInRolesNames(Set<String> names);



}
