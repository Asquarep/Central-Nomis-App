package org.nomis.central.repository;

import org.nomis.central.domain.entity.CboProjectKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CboProjectKeyRepository extends JpaRepository<CboProjectKey, UUID> {
    Optional<CboProjectKey> findByCboProjectId(String cboProjectId);
}