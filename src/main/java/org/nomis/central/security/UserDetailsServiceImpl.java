package org.nomis.central.security;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.entity.User;
import org.nomis.central.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static org.nomis.central.utils.Constants.ARCHIVED;
import static org.nomis.central.utils.Constants.DEACTIVATED;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    /**
     *
     * @param userName
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        try {
            User user = userRepository
                    .findByEmail(userName)
                    .orElseThrow(()-> new UsernameNotFoundException("not found"));

            if (user.getArchived() == DEACTIVATED || user.getArchived() == ARCHIVED) {
                throw new UsernameNotFoundException("User is archived or disabled");
            }
            UserPrincipal userPrincipal = new UserPrincipal(user);
            log.info("User auths: {}", userPrincipal.getAuthorities());
            return userPrincipal;
        } catch (Exception e) {
            throw new UsernameNotFoundException("not found");
        }
    }


}
