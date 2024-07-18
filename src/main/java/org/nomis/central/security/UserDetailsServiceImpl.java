package org.nomis.central.security;

import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.entity.User;
import org.nomis.central.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        try {
            User user = userRepository
                    .findByEmail(userName)
                    .orElseThrow(()-> new UsernameNotFoundException("not found"));

//            if (user.getArchived() == 2 || user.getArchived() == 1 || !user.isVerified()) {
//                throw new UsernameNotFoundException("User is archived or disabled");
//            }
            return new UserPrincipal(user);
        } catch (Exception e) {
            throw new UsernameNotFoundException("not found");
        }
    }
}
