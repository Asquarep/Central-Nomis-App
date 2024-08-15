package org.nomis.central.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.nomis.central.domain.dto.PermissionRequest;
import org.nomis.central.domain.dto.PermissionResponse;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Builder
@AllArgsConstructor@NoArgsConstructor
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
    @Column(name = "code", updatable = false)
    private String code;

//    @ManyToMany(mappedBy = "permissionByPermissionId")
//    private Collection<RolePermission> rolePermissions;


    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "permissions")
    @JsonIgnore
    private Set<Role> roles;

    @Basic
    @Column(name = "archived")
    private Integer archived =0;

    public static Permission fromDto(PermissionRequest permissionRequest){
        return Permission.builder()
                .description(permissionRequest.getDescription())
                .name(permissionRequest.getName())
                .build();
    }

}