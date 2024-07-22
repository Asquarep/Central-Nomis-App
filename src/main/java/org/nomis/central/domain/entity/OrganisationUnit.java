package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collection;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "organisation_unit", schema = "public", catalog = "nomis")
public class OrganisationUnit {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "name")
    private String name;
    @Basic
    @Column(name = "description")
    private String description;
    @Basic
    @Column(name = "organisation_unit_level_id")
    private Long organisationUnitLevelId;
    @Basic
    @Column(name = "parent_organisation_unit_id")
    private Long parentOrganisationUnitId;

    @Basic
    @Column(name = "details", columnDefinition = "JSON")
    private Object details;
    @Basic
    @Column(name = "datim_code")
    private String datimCode;

    @Basic
    @Column(name = "uid", insertable = false, updatable = false)
    private String organizationUuid;

    @OneToMany(mappedBy = "organisationUnitByOrganisationUnitId")
    private Collection<CboProjectLocation> cboProjectLocationsById;
    @ManyToOne
    @JoinColumn(name = "organisation_unit_level_id", referencedColumnName = "id", insertable = false, updatable = false)
    private OrganisationUnitLevel organisationUnitLevelByOrganisationUnitLevelId;
    @OneToMany(mappedBy = "organisationUnitByOrganisationUnitId")
    private Collection<OrganisationUnitHierarchy> organisationUnitHierarchiesById;
    @OneToMany(mappedBy = "organisationUnitByParentOrganisationUnitId")
    private Collection<OrganisationUnitHierarchy> organisationUnitHierarchiesById_0;

    @OneToMany(mappedBy = "OrgUnitId")
    private Collection<ApplicationUserOrganisationUnit> applicationUserOrganisationUnits;

    @Basic
    @Column(name = "archived")
    private Integer archived;

    @Transient
    private String parentOrganisationUnitName;
    @Transient
    private String parentParentOrganisationUnitName;
    @Transient
    private Long householdMaxCount;


}
