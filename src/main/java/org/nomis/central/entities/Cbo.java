package org.nomis.central.entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.Collection;

@Entity
public class Cbo {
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
    @Column(name = "code")
    private String code;
    @Basic
    @Column(name = "created_by")
    private String createdBy;
    @Basic
    @Column(name = "date_created")
    private Timestamp dateCreated;
    @Basic
    @Column(name = "modified_by")
    private String modifiedBy;
    @Basic
    @Column(name = "date_modified")
    private Timestamp dateModified;
    @Basic
    @Column(name = "archived")
    private Integer archived;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @OneToMany(mappedBy = "cboByCboId")
    private Collection<CboProject> cboProjectsById;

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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public Timestamp getDateModified() {
        return dateModified;
    }

    public void setDateModified(Timestamp dateModified) {
        this.dateModified = dateModified;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Cbo cbo = (Cbo) o;

        if (id != cbo.id) return false;
        if (name != null ? !name.equals(cbo.name) : cbo.name != null) return false;
        if (description != null ? !description.equals(cbo.description) : cbo.description != null) return false;
        if (code != null ? !code.equals(cbo.code) : cbo.code != null) return false;
        if (createdBy != null ? !createdBy.equals(cbo.createdBy) : cbo.createdBy != null) return false;
        if (dateCreated != null ? !dateCreated.equals(cbo.dateCreated) : cbo.dateCreated != null) return false;
        if (modifiedBy != null ? !modifiedBy.equals(cbo.modifiedBy) : cbo.modifiedBy != null) return false;
        if (dateModified != null ? !dateModified.equals(cbo.dateModified) : cbo.dateModified != null) return false;
        if (archived != null ? !archived.equals(cbo.archived) : cbo.archived != null) return false;
        if (uid != null ? !uid.equals(cbo.uid) : cbo.uid != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = (int) (id ^ (id >>> 32));
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + (description != null ? description.hashCode() : 0);
        result = 31 * result + (code != null ? code.hashCode() : 0);
        result = 31 * result + (createdBy != null ? createdBy.hashCode() : 0);
        result = 31 * result + (dateCreated != null ? dateCreated.hashCode() : 0);
        result = 31 * result + (modifiedBy != null ? modifiedBy.hashCode() : 0);
        result = 31 * result + (dateModified != null ? dateModified.hashCode() : 0);
        result = 31 * result + (archived != null ? archived.hashCode() : 0);
        result = 31 * result + (uid != null ? uid.hashCode() : 0);
        return result;
    }

    public Collection<CboProject> getCboProjectsById() {
        return cboProjectsById;
    }

    public void setCboProjectsById(Collection<CboProject> cboProjectsById) {
        this.cboProjectsById = cboProjectsById;
    }
}
