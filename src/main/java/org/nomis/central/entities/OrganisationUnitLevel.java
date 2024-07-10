package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.nomis.central.entity.Audit;

import java.sql.Timestamp;
import java.util.Collection;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "organisation_unit_level", schema = "public", catalog = "nomis")
public class OrganisationUnitLevel extends Audit {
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
    @Column(name = "status")
    private Integer status;
    @Basic
    @Column(name = "parent_organisation_unit_level_id")
    private Long parentOrganisationUnitLevelId;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @OneToMany(mappedBy = "organisationUnitLevelByOrganisationUnitLevelId")
    private Collection<OrganisationUnit> organisationUnitsById;
    @ManyToOne
    @JoinColumn(name = "parent_organisation_unit_level_id", referencedColumnName = "id")
    private OrganisationUnitLevel organisationUnitLevelByParentOrganisationUnitLevelId;
    @OneToMany(mappedBy = "organisationUnitLevelByParentOrganisationUnitLevelId")
    private Collection<OrganisationUnitLevel> organisationUnitLevelsById;


}
