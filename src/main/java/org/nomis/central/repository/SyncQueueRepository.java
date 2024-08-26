package org.nomis.central.repository;

import org.nomis.central.domain.entity.SyncQueue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SyncQueueRepository extends JpaRepository<SyncQueue,Long> {

    Optional<SyncQueue> findTopByIdOrderByIdDesc(Long id);

    Optional<SyncQueue> findTopByGenKey(String genKey);

}
