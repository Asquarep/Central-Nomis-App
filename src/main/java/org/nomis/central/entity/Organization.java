package org.nomis.central.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@ToString
@Table(name = "organization")
public class Organization extends Audit{
    @SequenceGenerator(
            name = "organization_id_seq",
            sequenceName = "organization_id_seq",
            allocationSize = 1)
    @GeneratedValue(generator = "organization_id_seq", strategy = GenerationType.SEQUENCE)
    @Id
    private Long id;
    @Column(name = "organization_name")
    private String name;
    @Column(name = "organization_description")
    private String description;
    @Column(name = "organization_type")
    private String type;
    @Column(unique = true, name = "organization_uuid")
    private String organizationUuid;
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "organization", cascade = CascadeType.ALL)
    private List<SubOrganization> subOrganizations = new ArrayList<>();

}