package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.nomis.central.entity.Audit;

import java.sql.Timestamp;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "organisation_unit_level", schema = "public")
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

}
