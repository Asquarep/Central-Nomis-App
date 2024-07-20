package org.nomis.central.repository;

import org.nomis.central.domain.entity.Token;
import org.nomis.central.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {

  Optional<Token>findByToken(String token);

  void deleteByUserId(long id);

    Optional<Token> findByUserAndToken(User user, String mfaToken);
}