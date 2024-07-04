package org.nomis.central.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
    @Column(name = "sub_organization_name")
    private String name;
    @Column(name = "sub_organization_description")
    private String description;
    private String subOrganizationUuid;
    @Column(name = "sub_organization_type")
    private String type;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;
}