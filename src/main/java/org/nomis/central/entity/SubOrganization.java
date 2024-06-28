package org.nomis.central.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "sub_organization")
public class SubOrganization extends Audit{
    @Id
    @SequenceGenerator(
            name = "sub_organization_id_seq",
            sequenceName = "sub_organization_id_seq",
            allocationSize = 1)
    @GeneratedValue(
            generator = "sub_organization_id_seq",
            strategy = GenerationType.SEQUENCE)
    private Long id;
    private String name;
    private String description;
    @Column(unique = true)
    private String subOrganizationUuid;
    private String type;
    @ManyToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

}