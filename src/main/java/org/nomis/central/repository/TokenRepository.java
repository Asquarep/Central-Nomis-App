package org.nomis.central.repository;

import org.nomis.central.domain.entity.Token;
import org.nomis.central.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {

  Optional<Token>findByToken(String token);


//  @Query("""
//   select t from Token  t inner join User u on t.user.id = u.id where U.id = :userId and (t.expired = false or t.revoked = false)
//   """)
//  List<Token> findAllValidTokenByUser(Long userId);


  void deleteByUserId(long id);

//    Optional<Token> findByUserAndToken(User user, String mfaToken);
}