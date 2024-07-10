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
@Table(name = "permission")
public class Permission extends Audit {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "description")
    private String description;
    @Basic
    @Column(name = "name")
    private String name;
    @Basic
    @Column(name = "uid", insertable = false, updatable = false)
    private String permissionUuid;

    @OneToMany(mappedBy = "permissionByPermissionId")
    private Collection<RolePermission> rolePermissions;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "permissions")
    @JsonIgnore
    private Set<Role> roles;

    @Basic
    @Column(name = "archived")
    private int archived=0;

}