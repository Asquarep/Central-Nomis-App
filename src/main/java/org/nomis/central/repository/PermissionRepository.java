package org.nomis.central.repository;

import org.nomis.central.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission,Long>{
}
