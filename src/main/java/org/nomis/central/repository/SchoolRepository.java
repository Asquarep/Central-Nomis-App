package org.nomis.central.repository;

import org.nomis.central.domain.entity.School;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SchoolRepository extends JpaRepository<School, Long> {
    Page<School> findByNameContaining(String name, Pageable pageable);

    Optional<School> findByName(String name);
    @Query(value = "SELECT name FROM public.school where name = ?1 and state=?2 and lga=?3", nativeQuery = true)
    Optional<School> getByNameAndStateIdAndLgaId(String name, Long stateId, Long lgaId);

    Optional<School> findByUid(UUID uid);
    List<School> findAllByArchivedOrderByName(int archived);

}
