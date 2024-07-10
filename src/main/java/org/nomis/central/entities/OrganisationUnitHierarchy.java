package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode
@Table(name = "organisation_unit_hierarchy", schema = "public", catalog = "nomis")
public class OrganisationUnitHierarchy {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "organisation_unit_id")
    private Long organisationUnitId;
    @Basic
    @Column(name = "parent_organisation_unit_id")
    private Long parentOrganisationUnitId;
    @Basic
    @Column(name = "organisation_unit_level_id")
    private Long organisationUnitLevelId;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @ManyToOne
    @JoinColumn(name = "organisation_unit_id", referencedColumnName = "id")
    private OrganisationUnit organisationUnitByOrganisationUnitId;
    @ManyToOne
    @JoinColumn(name = "parent_organisation_unit_id", referencedColumnName = "id")
    private OrganisationUnit organisationUnitByParentOrganisationUnitId;


}
