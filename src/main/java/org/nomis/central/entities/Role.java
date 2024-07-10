package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.nomis.central.entity.Audit;

import java.sql.Timestamp;
import java.util.Collection;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "role", schema = "public", catalog = "nomis")
public class Role extends Audit {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "name")
    private String name;
    @Basic
    @Column(name = "code")
    private String code;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @OneToMany(mappedBy = "roleByRoleId")
    private Collection<ApplicationUserRole> applicationUserRolesById;
    @OneToMany(mappedBy = "roleByRoleId")
    private Collection<RolePermission> rolePermissionsById;

}
