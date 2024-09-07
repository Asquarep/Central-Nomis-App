package org.nomis.central.repository;

import org.nomis.central.domain.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface PermissionRepository extends JpaRepository<Permission,Long>{


    Optional<Object> findByName(String permissionName);

    Optional<Permission> findByCode(String permissionName);

    @Query(value = "SELECT * FROM permission WHERE code in (?1) AND archived=0", nativeQuery = true)
    List<Permission> findAllInPermissionCodes(Set<String> codes);
}
