package org.nomis.central.entities;

import jakarta.persistence.*;

@Entity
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

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getOrganisationUnitId() {
        return organisationUnitId;
    }

    public void setOrganisationUnitId(Long organisationUnitId) {
        this.organisationUnitId = organisationUnitId;
    }

    public Long getParentOrganisationUnitId() {
        return parentOrganisationUnitId;
    }

    public void setParentOrganisationUnitId(Long parentOrganisationUnitId) {
        this.parentOrganisationUnitId = parentOrganisationUnitId;
    }

    public Long getOrganisationUnitLevelId() {
        return organisationUnitLevelId;
    }

    public void setOrganisationUnitLevelId(Long organisationUnitLevelId) {
        this.organisationUnitLevelId = organisationUnitLevelId;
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

        OrganisationUnitHierarchy that = (OrganisationUnitHierarchy) o;

        if (id != that.id) return false;
        if (organisationUnitId != null ? !organisationUnitId.equals(that.organisationUnitId) : that.organisationUnitId != null)
            return false;
        if (parentOrganisationUnitId != null ? !parentOrganisationUnitId.equals(that.parentOrganisationUnitId) : that.parentOrganisationUnitId != null)
            return false;
        if (organisationUnitLevelId != null ? !organisationUnitLevelId.equals(that.organisationUnitLevelId) : that.organisationUnitLevelId != null)
            return false;
        if (uid != null ? !uid.equals(that.uid) : that.uid != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = (int) (id ^ (id >>> 32));
        result = 31 * result + (organisationUnitId != null ? organisationUnitId.hashCode() : 0);
        result = 31 * result + (parentOrganisationUnitId != null ? parentOrganisationUnitId.hashCode() : 0);
        result = 31 * result + (organisationUnitLevelId != null ? organisationUnitLevelId.hashCode() : 0);
        result = 31 * result + (uid != null ? uid.hashCode() : 0);
        return result;
    }

    public OrganisationUnit getOrganisationUnitByOrganisationUnitId() {
        return organisationUnitByOrganisationUnitId;
    }

    public void setOrganisationUnitByOrganisationUnitId(OrganisationUnit organisationUnitByOrganisationUnitId) {
        this.organisationUnitByOrganisationUnitId = organisationUnitByOrganisationUnitId;
    }

    public OrganisationUnit getOrganisationUnitByParentOrganisationUnitId() {
        return organisationUnitByParentOrganisationUnitId;
    }

    public void setOrganisationUnitByParentOrganisationUnitId(OrganisationUnit organisationUnitByParentOrganisationUnitId) {
        this.organisationUnitByParentOrganisationUnitId = organisationUnitByParentOrganisationUnitId;
    }
}
