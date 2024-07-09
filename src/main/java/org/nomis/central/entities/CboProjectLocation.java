package org.nomis.central.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "cbo_project_location", schema = "public", catalog = "nomis")
public class CboProjectLocation {
    @Basic
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "cbo_project_id")
    private Long cboProjectId;
    @Basic
    @Column(name = "organisation_unit_id")
    private Long organisationUnitId;
    @Basic
    @Column(name = "archived")
    private Integer archived;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @Basic
    @Column(name = "cbo_project_uid")
    private Object cboProjectUid;
    @Basic
    @Column(name = "organisation_unit_uid")
    private Object organisationUnitUid;
    @ManyToOne
    @JoinColumn(name = "cbo_project_id", referencedColumnName = "id")
    private CboProject cboProjectByCboProjectId;
    @ManyToOne
    @JoinColumn(name = "organisation_unit_id", referencedColumnName = "id")
    private OrganisationUnit organisationUnitByOrganisationUnitId;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getCboProjectId() {
        return cboProjectId;
    }

    public void setCboProjectId(Long cboProjectId) {
        this.cboProjectId = cboProjectId;
    }

    public Long getOrganisationUnitId() {
        return organisationUnitId;
    }

    public void setOrganisationUnitId(Long organisationUnitId) {
        this.organisationUnitId = organisationUnitId;
    }

    public Integer getArchived() {
        return archived;
    }

    public void setArchived(Integer archived) {
        this.archived = archived;
    }

    public Object getUid() {
        return uid;
    }

    public void setUid(Object uid) {
        this.uid = uid;
    }

    public Object getCboProjectUid() {
        return cboProjectUid;
    }

    public void setCboProjectUid(Object cboProjectUid) {
        this.cboProjectUid = cboProjectUid;
    }

    public Object getOrganisationUnitUid() {
        return organisationUnitUid;
    }

    public void setOrganisationUnitUid(Object organisationUnitUid) {
        this.organisationUnitUid = organisationUnitUid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        CboProjectLocation that = (CboProjectLocation) o;

        if (id != that.id) return false;
        if (cboProjectId != null ? !cboProjectId.equals(that.cboProjectId) : that.cboProjectId != null) return false;
        if (organisationUnitId != null ? !organisationUnitId.equals(that.organisationUnitId) : that.organisationUnitId != null)
            return false;
        if (archived != null ? !archived.equals(that.archived) : that.archived != null) return false;
        if (uid != null ? !uid.equals(that.uid) : that.uid != null) return false;
        if (cboProjectUid != null ? !cboProjectUid.equals(that.cboProjectUid) : that.cboProjectUid != null)
            return false;
        if (organisationUnitUid != null ? !organisationUnitUid.equals(that.organisationUnitUid) : that.organisationUnitUid != null)
            return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = (int) (id ^ (id >>> 32));
        result = 31 * result + (cboProjectId != null ? cboProjectId.hashCode() : 0);
        result = 31 * result + (organisationUnitId != null ? organisationUnitId.hashCode() : 0);
        result = 31 * result + (archived != null ? archived.hashCode() : 0);
        result = 31 * result + (uid != null ? uid.hashCode() : 0);
        result = 31 * result + (cboProjectUid != null ? cboProjectUid.hashCode() : 0);
        result = 31 * result + (organisationUnitUid != null ? organisationUnitUid.hashCode() : 0);
        return result;
    }

    public CboProject getCboProjectByCboProjectId() {
        return cboProjectByCboProjectId;
    }

    public void setCboProjectByCboProjectId(CboProject cboProjectByCboProjectId) {
        this.cboProjectByCboProjectId = cboProjectByCboProjectId;
    }

    public OrganisationUnit getOrganisationUnitByOrganisationUnitId() {
        return organisationUnitByOrganisationUnitId;
    }

    public void setOrganisationUnitByOrganisationUnitId(OrganisationUnit organisationUnitByOrganisationUnitId) {
        this.organisationUnitByOrganisationUnitId = organisationUnitByOrganisationUnitId;
    }
}
