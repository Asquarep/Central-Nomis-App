package org.nomis.central.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "role")
public class Role {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "name")
    private String name;
    @Basic
    @Column(name = "description")
    private String description;
    @Basic
    @Column(name = "code", updatable = false)
    private String code;

    @OneToMany(mappedBy = "roleByRoleId")
    private Collection<ApplicationUserRole> applicationUserRolesById;

    @ManyToMany(mappedBy = "roles")
    @JsonIgnore
    private Set<User> user;


        @JoinTable(
            name = "role_permission",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id"))
    @ManyToMany(fetch = FetchType.LAZY)
    private Set<Permission> permissions;

    @Basic
    @Column(name = "archived")
    private int archived=0;

//    @ManyToMany(mappedBy = "roles")
    @ManyToMany
    @JsonIgnore
    private Set<Menu> menu;



}