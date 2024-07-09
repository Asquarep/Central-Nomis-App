package org.nomis.central.entities;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@Table(name = "application_user_cbo_project", schema = "public", catalog = "nomis")
public class ApplicationUserCboProject {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "created_by")
    private String createdBy;
    @Basic
    @Column(name = "date_created")
    private Timestamp dateCreated;
    @Basic
    @Column(name = "date_modified")
    private Timestamp dateModified;
    @Basic
    @Column(name = "modified_by")
    private String modifiedBy;
    @Basic
    @Column(name = "application_user_id")
    private Long applicationUserId;
    @Basic
    @Column(name = "archived")
    private Integer archived;
    @Basic
    @Column(name = "cbo_project_id")
    private Long cboProjectId;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @ManyToOne
    @JoinColumn(name = "application_user_id", referencedColumnName = "id")
    private ApplicationUser applicationUserByApplicationUserId;
    @ManyToOne
    @JoinColumn(name = "cbo_project_id", referencedColumnName = "id")
    private CboProject cboProjectByCboProjectId;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Timestamp getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Timestamp dateCreated) {
        this.dateCreated = dateCreated;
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

    public Long getApplicationUserId() {
        return applicationUserId;
    }

    public void setApplicationUserId(Long applicationUserId) {
        this.applicationUserId = applicationUserId;
    }

    public Integer getArchived() {
        return archived;
    }

    public void setArchived(Integer archived) {
        this.archived = archived;
    }

    public Long getCboProjectId() {
        return cboProjectId;
    }

    public void setCboProjectId(Long cboProjectId) {
        this.cboProjectId = cboProjectId;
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

        ApplicationUserCboProject that = (ApplicationUserCboProject) o;

        if (id != that.id) return false;
        if (createdBy != null ? !createdBy.equals(that.createdBy) : that.createdBy != null) return false;
        if (dateCreated != null ? !dateCreated.equals(that.dateCreated) : that.dateCreated != null) return false;
        if (dateModified != null ? !dateModified.equals(that.dateModified) : that.dateModified != null) return false;
        if (modifiedBy != null ? !modifiedBy.equals(that.modifiedBy) : that.modifiedBy != null) return false;
        if (applicationUserId != null ? !applicationUserId.equals(that.applicationUserId) : that.applicationUserId != null)
            return false;
        if (archived != null ? !archived.equals(that.archived) : that.archived != null) return false;
        if (cboProjectId != null ? !cboProjectId.equals(that.cboProjectId) : that.cboProjectId != null) return false;
        if (uid != null ? !uid.equals(that.uid) : that.uid != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = (int) (id ^ (id >>> 32));
        result = 31 * result + (createdBy != null ? createdBy.hashCode() : 0);
        result = 31 * result + (dateCreated != null ? dateCreated.hashCode() : 0);
        result = 31 * result + (dateModified != null ? dateModified.hashCode() : 0);
        result = 31 * result + (modifiedBy != null ? modifiedBy.hashCode() : 0);
        result = 31 * result + (applicationUserId != null ? applicationUserId.hashCode() : 0);
        result = 31 * result + (archived != null ? archived.hashCode() : 0);
        result = 31 * result + (cboProjectId != null ? cboProjectId.hashCode() : 0);
        result = 31 * result + (uid != null ? uid.hashCode() : 0);
        return result;
    }

    public ApplicationUser getApplicationUserByApplicationUserId() {
        return applicationUserByApplicationUserId;
    }

    public void setApplicationUserByApplicationUserId(ApplicationUser applicationUserByApplicationUserId) {
        this.applicationUserByApplicationUserId = applicationUserByApplicationUserId;
    }

    public CboProject getCboProjectByCboProjectId() {
        return cboProjectByCboProjectId;
    }

    public void setCboProjectByCboProjectId(CboProject cboProjectByCboProjectId) {
        this.cboProjectByCboProjectId = cboProjectByCboProjectId;
    }
}
