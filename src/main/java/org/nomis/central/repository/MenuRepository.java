package org.nomis.central.repository;

import org.nomis.central.domain.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface MenuRepository  extends JpaRepository<Menu, Long> {
    Optional<Menu> findByIdAndArchived(Long id, int archive);

    List<Menu> findAllByArchivedAndParentIdOrderByIdDesc(int archived, Integer parentId);

    List<Menu> findAllByArchivedAndParentIdOrderByPositionAsc(int archived, Integer parentId);

    List<Menu> findAllByArchivedOrderByPositionAsc(int archived);

    Optional<Menu> findByNameAndParentId(String name, Integer parentId);

    List<Menu> findAllByArchivedOrderByIdDesc(int archived);

    Optional<Menu> findByName(String name);


}
