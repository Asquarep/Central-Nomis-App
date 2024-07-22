package org.nomis.central.repository;

import org.nomis.central.domain.entity.Implementer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ImplementerRepository extends JpaRepository<Implementer, Long>, JpaSpecificationExecutor {

    Optional<Implementer> findByNameAndArchived(String name, int archived);

    @Query(value = "SELECT id FROM implementer WHERE archived=0", nativeQuery = true)
    List<Long> findAllId();

    @Query(value = "SELECT CASE WHEN COUNT(d) > 0 THEN TRUE ELSE FALSE END FROM implementer d " +
            "WHERE d.name = ?1", nativeQuery = true)
    Boolean nameExists(String name);
}

