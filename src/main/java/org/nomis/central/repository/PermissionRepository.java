package org.nomis.central.repository;

import org.nomis.central.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermissionRepository extends JpaRepository<Permission,Long>{


    Optional<Object> findByName(String permissionName);

    Optional<Permission> findByPermissionUuid(String permissionName);
}
