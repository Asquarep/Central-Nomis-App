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
    @Column(unique = true)
    private String roleUuid;
    @ManyToMany(mappedBy = "roles")
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private Set<User> user;
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "role")
    private List<Permission> permissions;

}