package org.nomis.central.security;

import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.entity.Role;
import org.nomis.central.domain.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;

import java.security.Principal;
import java.util.Collection;

import static org.nomis.central.utils.Constants.ARCHIVED;
import static org.nomis.central.utils.Constants.DEACTIVATED;

@Slf4j
public class UserPrincipal implements UserDetails, Principal {

    private final User user;
    private final Collection<? extends GrantedAuthority> authorities;

    public UserPrincipal(User user) {
        this.user = user;
        String[] roles = user.getRoles().stream()
                .map(Role::getCode)
                .toArray(String[]::new);
        this.authorities = AuthorityUtils.createAuthorityList(roles);


    }

    public User getUser() {
        return user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public boolean isVerified() {
        return user.isVerified() && user.getArchived() != DEACTIVATED && user.getArchived() != ARCHIVED;
    }

    @Override
    public String getName() {
        return user.getEmail();
    }
}
