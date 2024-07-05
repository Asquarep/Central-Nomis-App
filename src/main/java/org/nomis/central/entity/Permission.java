package org.nomis.central.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@Getter
@Setter
@Entity
@ToString
@Table(name = "permission")
public class Permission extends Audit {
    @SequenceGenerator(
            name = "permission_id_seq",
            sequenceName = "permission_id_seq",
            allocationSize = 1)
    @GeneratedValue(
            generator = "permission_id_seq",
            strategy = GenerationType.SEQUENCE)
    @Id
    private Long id;
    @Column(name = "permission_name")
    private String name;
    @Column(unique = true, name = "permission_uuid")
    private String permissionUuid;
    @Column(name = "permission_description")
    private String description;
    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "permissions")
    @JsonIgnore
    private Set<Role> roles;

}