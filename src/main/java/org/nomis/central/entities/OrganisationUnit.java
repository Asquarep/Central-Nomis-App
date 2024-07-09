package org.nomis.central.entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.Collection;

@Entity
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
    @Column(name = "archived")
    private Integer archived;
    @Basic
    @Column(name = "details")
    private Object details;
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
    @Column(name = "datim_code")
    private String datimCode;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @OneToMany(mappedBy = "organisationUnitByOrganisationUnitId")
    private Collection<CboProjectLocation> cboProjectLocationsById;
    @ManyToOne
    @JoinColumn(name = "organisation_unit_level_id", referencedColumnName = "id")
    private OrganisationUnitLevel organisationUnitLevelByOrganisationUnitLevelId;
    @OneToMany(mappedBy = "organisationUnitByOrganisationUnitId")
    private Collection<OrganisationUnitHierarchy> organisationUnitHierarchiesById;
    @OneToMany(mappedBy = "organisationUnitByParentOrganisationUnitId")
    private Collection<OrganisationUnitHierarchy> organisationUnitHierarchiesById_0;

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

    public Long getOrganisationUnitLevelId() {
        return organisationUnitLevelId;
    }

    public void setOrganisationUnitLevelId(Long organisationUnitLevelId) {
        this.organisationUnitLevelId = organisationUnitLevelId;
    }

    public Long getParentOrganisationUnitId() {
        return parentOrganisationUnitId;
    }

    public void setParentOrganisationUnitId(Long parentOrganisationUnitId) {
        this.parentOrganisationUnitId = parentOrganisationUnitId;
    }

    public Integer getArchived() {
        return archived;
    }

    public void setArchived(Integer archived) {
        this.archived = archived;
    }

    public Object getDetails() {
        return details;
    }

    public void setDetails(Object details) {
        this.details = details;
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

    public String getDatimCode() {
        return datimCode;
    }

    public void setDatimCode(String datimCode) {
        this.datimCode = datimCode;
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

        OrganisationUnit that = (OrganisationUnit) o;

        if (id != that.id) return false;
        if (name != null ? !name.equals(that.name) : that.name != null) return false;
        if (description != null ? !description.equals(that.description) : that.description != null) return false;
        if (organisationUnitLevelId != null ? !organisationUnitLevelId.equals(that.organisationUnitLevelId) : that.organisationUnitLevelId != null)
            return false;
        if (parentOrganisationUnitId != null ? !parentOrganisationUnitId.equals(that.parentOrganisationUnitId) : that.parentOrganisationUnitId != null)
            return false;
        if (archived != null ? !archived.equals(that.archived) : that.archived != null) return false;
        if (details != null ? !details.equals(that.details) : that.details != null) return false;
        if (dateCreated != null ? !dateCreated.equals(that.dateCreated) : that.dateCreated != null) return false;
        if (createdBy != null ? !createdBy.equals(that.createdBy) : that.createdBy != null) return false;
        if (dateModified != null ? !dateModified.equals(that.dateModified) : that.dateModified != null) return false;
        if (modifiedBy != null ? !modifiedBy.equals(that.modifiedBy) : that.modifiedBy != null) return false;
        if (datimCode != null ? !datimCode.equals(that.datimCode) : that.datimCode != null) return false;
        if (uid != null ? !uid.equals(that.uid) : that.uid != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = (int) (id ^ (id >>> 32));
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + (description != null ? description.hashCode() : 0);
        result = 31 * result + (organisationUnitLevelId != null ? organisationUnitLevelId.hashCode() : 0);
        result = 31 * result + (parentOrganisationUnitId != null ? parentOrganisationUnitId.hashCode() : 0);
        result = 31 * result + (archived != null ? archived.hashCode() : 0);
        result = 31 * result + (details != null ? details.hashCode() : 0);
        result = 31 * result + (dateCreated != null ? dateCreated.hashCode() : 0);
        result = 31 * result + (createdBy != null ? createdBy.hashCode() : 0);
        result = 31 * result + (dateModified != null ? dateModified.hashCode() : 0);
        result = 31 * result + (modifiedBy != null ? modifiedBy.hashCode() : 0);
        result = 31 * result + (datimCode != null ? datimCode.hashCode() : 0);
        result = 31 * result + (uid != null ? uid.hashCode() : 0);
        return result;
    }

    public Collection<CboProjectLocation> getCboProjectLocationsById() {
        return cboProjectLocationsById;
    }

    public void setCboProjectLocationsById(Collection<CboProjectLocation> cboProjectLocationsById) {
        this.cboProjectLocationsById = cboProjectLocationsById;
    }

    public OrganisationUnitLevel getOrganisationUnitLevelByOrganisationUnitLevelId() {
        return organisationUnitLevelByOrganisationUnitLevelId;
    }

    public void setOrganisationUnitLevelByOrganisationUnitLevelId(OrganisationUnitLevel organisationUnitLevelByOrganisationUnitLevelId) {
        this.organisationUnitLevelByOrganisationUnitLevelId = organisationUnitLevelByOrganisationUnitLevelId;
    }

    public Collection<OrganisationUnitHierarchy> getOrganisationUnitHierarchiesById() {
        return organisationUnitHierarchiesById;
    }

    public void setOrganisationUnitHierarchiesById(Collection<OrganisationUnitHierarchy> organisationUnitHierarchiesById) {
        this.organisationUnitHierarchiesById = organisationUnitHierarchiesById;
    }

    public Collection<OrganisationUnitHierarchy> getOrganisationUnitHierarchiesById_0() {
        return organisationUnitHierarchiesById_0;
    }

    public void setOrganisationUnitHierarchiesById_0(Collection<OrganisationUnitHierarchy> organisationUnitHierarchiesById_0) {
        this.organisationUnitHierarchiesById_0 = organisationUnitHierarchiesById_0;
    }
}
