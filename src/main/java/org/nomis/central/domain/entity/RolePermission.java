package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Entity
@Data
@EqualsAndHashCode
@Table(name = "role_permission", schema = "public", catalog = "nomis")
@IdClass(RolePermissionPK.class)
public class RolePermission {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "role_id")
    private long roleId;
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "permission_id")
    private long permissionId;
    @Basic
    @Column(name = "uid", insertable = false, updatable = false)
    private String uid;

//    @ManyToMany
//    @JoinColumn(name = "permission_id", referencedColumnName = "id", insertable = false, updatable = false)
//    private List<Permission> permissionByPermissionId;


}
