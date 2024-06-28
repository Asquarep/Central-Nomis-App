package org.nomis.central.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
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
    private String name;
    @Column(unique = true)
    private String permissionUuid;
    private String description;
    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

}