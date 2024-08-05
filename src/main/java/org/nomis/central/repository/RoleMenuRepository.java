package org.nomis.central.repository;

import org.nomis.central.domain.entity.RoleMenu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleMenuRepository extends JpaRepository<RoleMenu, Long> {

    void deleteByMenuId(Long menuId);
}
