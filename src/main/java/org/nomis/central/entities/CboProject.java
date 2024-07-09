package org.nomis.central.entities;

import jakarta.persistence.*;

import java.util.Collection;

@Entity
@Table(name = "cbo_project", schema = "public", catalog = "nomis")
public class CboProject {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "cbo_id")
    private Long cboId;
    @Basic
    @Column(name = "donor_id")
    private Long donorId;
    @Basic
    @Column(name = "implementer_id")
    private Long implementerId;
    @Basic
    @Column(name = "archived")
    private Long archived;
    @Basic
    @Column(name = "description")
    private String description;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @Basic
    @Column(name = "cbo_uid")
    private Object cboUid;
    @Basic
    @Column(name = "donor_uid")
    private Object donorUid;
    @Basic
    @Column(name = "implementer_uid")
    private Object implementerUid;
    @OneToMany(mappedBy = "cboProjectByCboProjectId")
    private Collection<ApplicationUserCboProject> applicationUserCboProjectsById;
    @ManyToOne
    @JoinColumn(name = "cbo_id", referencedColumnName = "id")
    private Cbo cboByCboId;
    @ManyToOne
    @JoinColumn(name = "donor_id", referencedColumnName = "id")
    private Donor donorByDonorId;
    @ManyToOne
    @JoinColumn(name = "implementer_id", referencedColumnName = "id")
    private Implementer implementerByImplementerId;
    @OneToMany(mappedBy = "cboProjectByCboProjectId")
    private Collection<CboProjectLocation> cboProjectLocationsById;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getCboId() {
        return cboId;
    }

    public void setCboId(Long cboId) {
        this.cboId = cboId;
    }

    public Long getDonorId() {
        return donorId;
    }

    public void setDonorId(Long donorId) {
        this.donorId = donorId;
    }

    public Long getImplementerId() {
        return implementerId;
    }

    public void setImplementerId(Long implementerId) {
        this.implementerId = implementerId;
    }

    public Long getArchived() {
        return archived;
    }

    public void setArchived(Long archived) {
        this.archived = archived;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Object getUid() {
        return uid;
    }

    public void setUid(Object uid) {
        this.uid = uid;
    }

    public Object getCboUid() {
        return cboUid;
    }

    public void setCboUid(Object cboUid) {
        this.cboUid = cboUid;
    }

    public Object getDonorUid() {
        return donorUid;
    }

    public void setDonorUid(Object donorUid) {
        this.donorUid = donorUid;
    }

    public Object getImplementerUid() {
        return implementerUid;
    }

    public void setImplementerUid(Object implementerUid) {
        this.implementerUid = implementerUid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        CboProject that = (CboProject) o;

        if (id != that.id) return false;
        if (cboId != null ? !cboId.equals(that.cboId) : that.cboId != null) return false;
        if (donorId != null ? !donorId.equals(that.donorId) : that.donorId != null) return false;
        if (implementerId != null ? !implementerId.equals(that.implementerId) : that.implementerId != null)
            return false;
        if (archived != null ? !archived.equals(that.archived) : that.archived != null) return false;
        if (description != null ? !description.equals(that.description) : that.description != null) return false;
        if (uid != null ? !uid.equals(that.uid) : that.uid != null) return false;
        if (cboUid != null ? !cboUid.equals(that.cboUid) : that.cboUid != null) return false;
        if (donorUid != null ? !donorUid.equals(that.donorUid) : that.donorUid != null) return false;
        if (implementerUid != null ? !implementerUid.equals(that.implementerUid) : that.implementerUid != null)
            return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = (int) (id ^ (id >>> 32));
        result = 31 * result + (cboId != null ? cboId.hashCode() : 0);
        result = 31 * result + (donorId != null ? donorId.hashCode() : 0);
        result = 31 * result + (implementerId != null ? implementerId.hashCode() : 0);
        result = 31 * result + (archived != null ? archived.hashCode() : 0);
        result = 31 * result + (description != null ? description.hashCode() : 0);
        result = 31 * result + (uid != null ? uid.hashCode() : 0);
        result = 31 * result + (cboUid != null ? cboUid.hashCode() : 0);
        result = 31 * result + (donorUid != null ? donorUid.hashCode() : 0);
        result = 31 * result + (implementerUid != null ? implementerUid.hashCode() : 0);
        return result;
    }

    public Collection<ApplicationUserCboProject> getApplicationUserCboProjectsById() {
        return applicationUserCboProjectsById;
    }

    public void setApplicationUserCboProjectsById(Collection<ApplicationUserCboProject> applicationUserCboProjectsById) {
        this.applicationUserCboProjectsById = applicationUserCboProjectsById;
    }

    public Cbo getCboByCboId() {
        return cboByCboId;
    }

    public void setCboByCboId(Cbo cboByCboId) {
        this.cboByCboId = cboByCboId;
    }

    public Donor getDonorByDonorId() {
        return donorByDonorId;
    }

    public void setDonorByDonorId(Donor donorByDonorId) {
        this.donorByDonorId = donorByDonorId;
    }

    public Implementer getImplementerByImplementerId() {
        return implementerByImplementerId;
    }

    public void setImplementerByImplementerId(Implementer implementerByImplementerId) {
        this.implementerByImplementerId = implementerByImplementerId;
    }

    public Collection<CboProjectLocation> getCboProjectLocationsById() {
        return cboProjectLocationsById;
    }

    public void setCboProjectLocationsById(Collection<CboProjectLocation> cboProjectLocationsById) {
        this.cboProjectLocationsById = cboProjectLocationsById;
    }
}
