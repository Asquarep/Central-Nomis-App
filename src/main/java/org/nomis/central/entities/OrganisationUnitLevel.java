package org.nomis.central.entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.Collection;

@Entity
@Table(name = "organisation_unit_level", schema = "public", catalog = "nomis")
public class OrganisationUnitLevel {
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
    @Column(name = "archived")
    private Integer archived;
    @Basic
    @Column(name = "status")
    private Integer status;
    @Basic
    @Column(name = "date_created")
    private Timestamp dateCreated;
    @Basic
    @Column(name = "created_by")
    private String createdBy;
    @Basic
    @Column(name = "date_modified")
    private Timestamp dateModified;
    @Basic
    @Column(name = "modified_by")
    private String modifiedBy;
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

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getArchived() {
        return archived;
    }

    public void setArchived(Integer archived) {
        this.archived = archived;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Timestamp getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Timestamp dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Timestamp getDateModified() {
        return dateModified;
    }

    public void setDateModified(Timestamp dateModified) {
        this.dateModified = dateModified;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public Long getParentOrganisationUnitLevelId() {
        return parentOrganisationUnitLevelId;
    }

    public void setParentOrganisationUnitLevelId(Long parentOrganisationUnitLevelId) {
        this.parentOrganisationUnitLevelId = parentOrganisationUnitLevelId;
    }

    public Object getUid() {
        return uid;
    }

    public void setUid(Object uid) {
        this.uid = uid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        OrganisationUnitLevel that = (OrganisationUnitLevel) o;

        if (id != that.id) return false;
        if (name != null ? !name.equals(that.name) : that.name != null) return false;
        if (description != null ? !description.equals(that.description) : that.description != null) return false;
        if (archived != null ? !archived.equals(that.archived) : that.archived != null) return false;
        if (status != null ? !status.equals(that.status) : that.status != null) return false;
        if (dateCreated != null ? !dateCreated.equals(that.dateCreated) : that.dateCreated != null) return false;
        if (createdBy != null ? !createdBy.equals(that.createdBy) : that.createdBy != null) return false;
        if (dateModified != null ? !dateModified.equals(that.dateModified) : that.dateModified != null) return false;
        if (modifiedBy != null ? !modifiedBy.equals(that.modifiedBy) : that.modifiedBy != null) return false;
        if (parentOrganisationUnitLevelId != null ? !parentOrganisationUnitLevelId.equals(that.parentOrganisationUnitLevelId) : that.parentOrganisationUnitLevelId != null)
            return false;
        if (uid != null ? !uid.equals(that.uid) : that.uid != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = (int) (id ^ (id >>> 32));
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + (description != null ? description.hashCode() : 0);
        result = 31 * result + (archived != null ? archived.hashCode() : 0);
        result = 31 * result + (status != null ? status.hashCode() : 0);
        result = 31 * result + (dateCreated != null ? dateCreated.hashCode() : 0);
        result = 31 * result + (createdBy != null ? createdBy.hashCode() : 0);
        result = 31 * result + (dateModified != null ? dateModified.hashCode() : 0);
        result = 31 * result + (modifiedBy != null ? modifiedBy.hashCode() : 0);
        result = 31 * result + (parentOrganisationUnitLevelId != null ? parentOrganisationUnitLevelId.hashCode() : 0);
        result = 31 * result + (uid != null ? uid.hashCode() : 0);
        return result;
    }

    public Collection<OrganisationUnit> getOrganisationUnitsById() {
        return organisationUnitsById;
    }

    public void setOrganisationUnitsById(Collection<OrganisationUnit> organisationUnitsById) {
        this.organisationUnitsById = organisationUnitsById;
    }

    public OrganisationUnitLevel getOrganisationUnitLevelByParentOrganisationUnitLevelId() {
        return organisationUnitLevelByParentOrganisationUnitLevelId;
    }

    public void setOrganisationUnitLevelByParentOrganisationUnitLevelId(OrganisationUnitLevel organisationUnitLevelByParentOrganisationUnitLevelId) {
        this.organisationUnitLevelByParentOrganisationUnitLevelId = organisationUnitLevelByParentOrganisationUnitLevelId;
    }

    public Collection<OrganisationUnitLevel> getOrganisationUnitLevelsById() {
        return organisationUnitLevelsById;
    }

    public void setOrganisationUnitLevelsById(Collection<OrganisationUnitLevel> organisationUnitLevelsById) {
        this.organisationUnitLevelsById = organisationUnitLevelsById;
    }
}
