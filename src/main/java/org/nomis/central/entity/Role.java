package org.nomis.central.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "role")
public class Role extends Audit{
    @SequenceGenerator(name = "role_id_seq", sequenceName = "role_id_seq", allocationSize = 1)
    @GeneratedValue(generator = "role_id_seq", strategy = GenerationType.SEQUENCE)
    @Id
    private Long id;
    @Column(name = "role_name")
    private String name;
    @Column(name = "role_description")
    private String description;
    @Column(unique = true, name = "role_uuid")
    private String roleUuid;
    @ManyToMany(mappedBy = "roles")
    @JsonIgnore
    private Set<User> user;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "role_permission",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id"))
    private Set<Permission> permissions;

    //private Set<Menu> menu;


}