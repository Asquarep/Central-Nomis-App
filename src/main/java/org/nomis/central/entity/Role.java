package org.nomis.central.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Collection;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "role")
public class Role extends Audit {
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
    @Column(name = "uid", insertable = false, updatable = false)
    private String roleUuid;

    @OneToMany(mappedBy = "roleByRoleId")
    private Collection<ApplicationUserRole> applicationUserRolesById;

   /* @OneToMany(mappedBy = "roleByRoleId")
    private Collection<RolePermission> rolePermissionsById;*/
    @ManyToMany(mappedBy = "roles")
    @JsonIgnore
    private Set<User> user;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "role_permission",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id"))
    private Set<Permission> permissions;

    @Basic
    @Column(name = "archived")
    private int archived=0;

}