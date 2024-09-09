package org.nomis.central.repository;

import org.nomis.central.domain.entity.SyncServerConfig;

import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;
import java.util.UUID;

public interface SyncServerConfigRepository extends PagingAndSortingRepository<SyncServerConfig, UUID> {

    Optional<SyncServerConfig> findByServerName(String serverName);
}
