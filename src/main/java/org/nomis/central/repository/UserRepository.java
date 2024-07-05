package org.nomis.central.repository;

import org.nomis.central.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    @EntityGraph(attributePaths = "role")
    @Query(value = "SELECT u FROM User u WHERE u.userName = ?1 ", nativeQuery = true)
    Optional<User> findOneWithRoleByUserName(String userName);

    Optional<User> findByUserUuid(String userUuId);
//    @Override
//    List<User> findAllUsers();
}
