package org.nomis.central.repository;

import org.nomis.central.domain.entity.ConfigFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ConfigFileRepository extends JpaRepository<ConfigFile, String> {

    Optional<ConfigFile> findByVersion(String version);

    Optional<ConfigFile> findByActive(boolean active);

    Optional<ConfigFile> findByIdAndActive(String id, boolean active);

    List<ConfigFile> findAllByOrderByCreatedAtDesc();

    List<ConfigFile> findAllByVersion(String version);
}
