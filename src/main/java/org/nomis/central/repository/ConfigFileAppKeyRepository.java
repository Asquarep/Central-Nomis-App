package org.nomis.central.repository;

import org.nomis.central.domain.entity.ConfigFileAppKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConfigFileAppKeyRepository extends JpaRepository<ConfigFileAppKey, String> {

    Optional<ConfigFileAppKey> findByActive(boolean active);
}
