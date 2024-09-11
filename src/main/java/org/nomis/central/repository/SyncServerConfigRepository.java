package org.nomis.central.repository;

import org.jetbrains.annotations.NotNull;
import org.nomis.central.domain.entity.SyncServerConfig;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;
import java.util.UUID;

public interface SyncServerConfigRepository extends JpaRepository<SyncServerConfig, UUID> {

    Optional<SyncServerConfig> findByServerName(String serverName);


}
