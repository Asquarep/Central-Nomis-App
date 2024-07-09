package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Entity
@Table(name = "role_permission", schema = "public")
@IdClass(RolePermissionPK.class)
@Data
@EqualsAndHashCode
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
    @Column(name = "uid")
    private Object uid;

}
