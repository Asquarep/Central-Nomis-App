package org.nomis.central.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "organization")
public class Organization extends Audit{
    @SequenceGenerator(
            name = "organization_id_seq",
            sequenceName = "organization_id_seq",
            allocationSize = 1)
    @GeneratedValue(generator = "organization_id_seq", strategy = GenerationType.SEQUENCE)
    @Id
    @Column(name = "organization_name")
    private String name;
    @Column(name = "organization_description")
    private String description;
    @Column(name = "organization_type")
    private String type;
    @Column(unique = true)
    private String organizationUuid;
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "organization")
    private List<SubOrganization> subOrganizations;
}