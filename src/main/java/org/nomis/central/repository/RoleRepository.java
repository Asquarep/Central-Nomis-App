package org.nomis.central.repository;

import org.nomis.central.domain.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(String name);

    Optional<Role> findByCode(String code);

    @Query(value = "SELECT * FROM role WHERE code in (?1) AND archived=0", nativeQuery = true)
    List<Role> findAllInRolesCodes(Set<String> codes);
}
