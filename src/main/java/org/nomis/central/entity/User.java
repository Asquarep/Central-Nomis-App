package org.nomis.central.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.security.Principal;
import java.util.Collection;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "application_user", schema = "public")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User extends Audit implements UserDetails, Principal {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "user_name")
    private String userName;
    @Basic
    @Column(name = "password")
    private String password;
    @Basic
    @Column(name = "first_name")
    private String firstName;
    @Basic
    @Column(name = "last_name")
    private String lastName;
    @Basic
    @Column(name = "other_names")
    private String otherNames;
    @Basic
    @Column(name = "email")
    private String email;
    @Basic
    @Column(name = "phone_number")
    private String phoneNumber;
    @Basic
    @Column(name = "current_cbo_project_id")
    private Long currentCboProjectId;
    @Basic
    @Column(name = "enabled")
    private boolean enabled;
    @Basic
    @Column(name = "account_locked")
    private boolean accountLocked;

    @Basic
    @Column(name = "gender")
    private String gender;
    @Basic
    @Column(name = "uid", insertable = false, updatable = false)
    private UUID userUuid;

    @OneToMany(mappedBy = "applicationUserByApplicationUserId")
    private Collection<ApplicationUserCboProject> applicationUserCboProjectsById;


   /* @JoinColumns({
            @JoinColumn(name = "userId", referencedColumnName = "user_id"),
            @JoinColumn(name = "roleId", referencedColumnName = "role_id")
    })
    @ManyToOne
    private ApplicationUserRole applicationUserRole;*/

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "application_user_role",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles;

    @OneToMany(mappedBy = "userByUserId")
    private Collection<ApplicationUserRole> applicationUserRolesById;

    @Override
    public String getName() {
        return email;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.roles
                .stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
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

    @OneToMany(mappedBy = "applicationUserByUserId", cascade = CascadeType.PERSIST)
    private Collection<ApplicationUserOrganisationUnit> applicationUserOrganisationUnits;

    @Basic
    @Column(name = "current_organisation_unit_id")
    private Long currentOrganisationUnitId;

    @Basic
    @Column(name = "archived")
    private int archived;

    @Transient
    private String fullName = firstName + " " + lastName;

}
