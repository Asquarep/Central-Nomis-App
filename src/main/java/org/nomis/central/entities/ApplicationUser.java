package org.nomis.central.entities;

import jakarta.persistence.*;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Collection;

@Entity
@Table(name = "application_user", schema = "public", catalog = "nomis")
public class ApplicationUser {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "user_name")
    private String userName;
    @Basic
    @Column(name = "password")
    private String password;
    @Basic
    @Column(name = "first_name")
    private String firstName;
    @Basic
    @Column(name = "last_name")
    private String lastName;
    @Basic
    @Column(name = "other_names")
    private String otherNames;
    @Basic
    @Column(name = "email")
    private String email;
    @Basic
    @Column(name = "phone_number")
    private String phoneNumber;
    @Basic
    @Column(name = "current_cbo_project_id")
    private Long currentCboProjectId;
    @Basic
    @Column(name = "date_created")
    private Timestamp dateCreated;
    @Basic
    @Column(name = "activation_key")
    private String activationKey;
    @Basic
    @Column(name = "date_reset")
    private Date dateReset;
    @Basic
    @Column(name = "reset_key")
    private String resetKey;
    @Basic
    @Column(name = "time_uploaded")
    private Object timeUploaded;
    @Basic
    @Column(name = "archived")
    private Integer archived;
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
    @Column(name = "gender")
    private String gender;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @OneToMany(mappedBy = "applicationUserByApplicationUserId")
    private Collection<ApplicationUserCboProject> applicationUserCboProjectsById;
    @OneToMany(mappedBy = "applicationUserByUserId")
    private Collection<ApplicationUserRole> applicationUserRolesById;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getOtherNames() {
        return otherNames;
    }

    public void setOtherNames(String otherNames) {
        this.otherNames = otherNames;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Long getCurrentCboProjectId() {
        return currentCboProjectId;
    }

    public void setCurrentCboProjectId(Long currentCboProjectId) {
        this.currentCboProjectId = currentCboProjectId;
    }

    public Timestamp getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Timestamp dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getActivationKey() {
        return activationKey;
    }

    public void setActivationKey(String activationKey) {
        this.activationKey = activationKey;
    }

    public Date getDateReset() {
        return dateReset;
    }

    public void setDateReset(Date dateReset) {
        this.dateReset = dateReset;
    }

    public String getResetKey() {
        return resetKey;
    }

    public void setResetKey(String resetKey) {
        this.resetKey = resetKey;
    }

    public Object getTimeUploaded() {
        return timeUploaded;
    }

    public void setTimeUploaded(Object timeUploaded) {
        this.timeUploaded = timeUploaded;
    }

    public Integer getArchived() {
        return archived;
    }

    public void setArchived(Integer archived) {
        this.archived = archived;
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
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

        ApplicationUser that = (ApplicationUser) o;

        if (id != that.id) return false;
        if (userName != null ? !userName.equals(that.userName) : that.userName != null) return false;
        if (password != null ? !password.equals(that.password) : that.password != null) return false;
        if (firstName != null ? !firstName.equals(that.firstName) : that.firstName != null) return false;
        if (lastName != null ? !lastName.equals(that.lastName) : that.lastName != null) return false;
        if (otherNames != null ? !otherNames.equals(that.otherNames) : that.otherNames != null) return false;
        if (email != null ? !email.equals(that.email) : that.email != null) return false;
        if (phoneNumber != null ? !phoneNumber.equals(that.phoneNumber) : that.phoneNumber != null) return false;
        if (currentCboProjectId != null ? !currentCboProjectId.equals(that.currentCboProjectId) : that.currentCboProjectId != null)
            return false;
        if (dateCreated != null ? !dateCreated.equals(that.dateCreated) : that.dateCreated != null) return false;
        if (activationKey != null ? !activationKey.equals(that.activationKey) : that.activationKey != null)
            return false;
        if (dateReset != null ? !dateReset.equals(that.dateReset) : that.dateReset != null) return false;
        if (resetKey != null ? !resetKey.equals(that.resetKey) : that.resetKey != null) return false;
        if (timeUploaded != null ? !timeUploaded.equals(that.timeUploaded) : that.timeUploaded != null) return false;
        if (archived != null ? !archived.equals(that.archived) : that.archived != null) return false;
        if (createdBy != null ? !createdBy.equals(that.createdBy) : that.createdBy != null) return false;
        if (dateModified != null ? !dateModified.equals(that.dateModified) : that.dateModified != null) return false;
        if (modifiedBy != null ? !modifiedBy.equals(that.modifiedBy) : that.modifiedBy != null) return false;
        if (gender != null ? !gender.equals(that.gender) : that.gender != null) return false;
        if (uid != null ? !uid.equals(that.uid) : that.uid != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = (int) (id ^ (id >>> 32));
        result = 31 * result + (userName != null ? userName.hashCode() : 0);
        result = 31 * result + (password != null ? password.hashCode() : 0);
        result = 31 * result + (firstName != null ? firstName.hashCode() : 0);
        result = 31 * result + (lastName != null ? lastName.hashCode() : 0);
        result = 31 * result + (otherNames != null ? otherNames.hashCode() : 0);
        result = 31 * result + (email != null ? email.hashCode() : 0);
        result = 31 * result + (phoneNumber != null ? phoneNumber.hashCode() : 0);
        result = 31 * result + (currentCboProjectId != null ? currentCboProjectId.hashCode() : 0);
        result = 31 * result + (dateCreated != null ? dateCreated.hashCode() : 0);
        result = 31 * result + (activationKey != null ? activationKey.hashCode() : 0);
        result = 31 * result + (dateReset != null ? dateReset.hashCode() : 0);
        result = 31 * result + (resetKey != null ? resetKey.hashCode() : 0);
        result = 31 * result + (timeUploaded != null ? timeUploaded.hashCode() : 0);
        result = 31 * result + (archived != null ? archived.hashCode() : 0);
        result = 31 * result + (createdBy != null ? createdBy.hashCode() : 0);
        result = 31 * result + (dateModified != null ? dateModified.hashCode() : 0);
        result = 31 * result + (modifiedBy != null ? modifiedBy.hashCode() : 0);
        result = 31 * result + (gender != null ? gender.hashCode() : 0);
        result = 31 * result + (uid != null ? uid.hashCode() : 0);
        return result;
    }

    public Collection<ApplicationUserCboProject> getApplicationUserCboProjectsById() {
        return applicationUserCboProjectsById;
    }

    public void setApplicationUserCboProjectsById(Collection<ApplicationUserCboProject> applicationUserCboProjectsById) {
        this.applicationUserCboProjectsById = applicationUserCboProjectsById;
    }

    public Collection<ApplicationUserRole> getApplicationUserRolesById() {
        return applicationUserRolesById;
    }

    public void setApplicationUserRolesById(Collection<ApplicationUserRole> applicationUserRolesById) {
        this.applicationUserRolesById = applicationUserRolesById;
    }
}
