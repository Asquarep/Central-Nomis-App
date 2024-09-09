package org.nomis.central.repository;

import org.nomis.central.domain.entity.Donor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long>, JpaSpecificationExecutor {

    Optional<Donor> findByNameAndArchived(String name, int archived);

    Optional<Donor> findByCode(String code);

    @Query(value = "SELECT id FROM donor WHERE archived=0", nativeQuery = true)
    List<Long> findAllId();

    List<Donor> findAllByArchivedOrderByIdDesc(int archived);

    Page<Donor> findAllByArchivedOrderByIdDesc(int archived, Pageable pageable);

    @Query(value = "SELECT CASE WHEN COUNT(d) > 0 THEN TRUE ELSE FALSE END FROM donor d WHERE d.name = ?1 AND d.archived = 0", nativeQuery = true)
    Boolean nameExists(String name);

//    Optional<Donor> findByUid(UUID uid);

}

