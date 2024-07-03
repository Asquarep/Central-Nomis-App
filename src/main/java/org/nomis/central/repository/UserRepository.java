package org.nomis.central.repository;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);


    Optional<User> findByUserUuid(String userUuId);
}
