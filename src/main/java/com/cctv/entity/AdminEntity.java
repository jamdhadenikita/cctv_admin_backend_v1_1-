package com.cctv.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "admin_table")
public class AdminEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "admin_id", unique = true, nullable = false, length = 50)
    private String adminId;

    @Column(name = "admin_first_name", nullable = false, length = 100)
    private String adminFirstName;

    @Column(name = "admin_last_name", length = 100)
    private String adminLastName;

    @Column(name = "admin_mobile_number", unique = true, length = 20)
    private String adminMobileNumber;

    @Column(name = "admin_address", columnDefinition = "TEXT")
    private String adminAddress;

    @Column(name = "admin_email", unique = true, length = 150)
    private String adminEmail;

    @Column(name = "admin_role", nullable = false, length = 50)
    private String adminRole;

    @Column(name = "admin_password", nullable = false)
    private String adminPassword;

    @Column(name = "admin_department", length = 100)
    private String adminDepartment;

    @Column(name = "admin_is_active", nullable = false)
    private Boolean adminIsActive = true;

    @Column(name = "admin_is_locked", nullable = false)
    private Boolean adminIsLocked = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    public AdminEntity() {}

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (adminIsActive == null) adminIsActive = true;
        if (adminIsLocked == null) adminIsLocked = false;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Static builder method
    public static AdminEntityBuilder builder() {
        return new AdminEntityBuilder();
    }

    // Builder class
    public static class AdminEntityBuilder {
        private String adminId;
        private String adminFirstName;
        private String adminLastName;
        private String adminMobileNumber;
        private String adminAddress;
        private String adminEmail;
        private String adminRole;
        private String adminPassword;
        private String adminDepartment;
        private Boolean adminIsActive;
        private Boolean adminIsLocked;

        public AdminEntityBuilder adminId(String adminId) {
            this.adminId = adminId;
            return this;
        }

        public AdminEntityBuilder adminFirstName(String adminFirstName) {
            this.adminFirstName = adminFirstName;
            return this;
        }

        public AdminEntityBuilder adminLastName(String adminLastName) {
            this.adminLastName = adminLastName;
            return this;
        }

        public AdminEntityBuilder adminMobileNumber(String adminMobileNumber) {
            this.adminMobileNumber = adminMobileNumber;
            return this;
        }

        public AdminEntityBuilder adminAddress(String adminAddress) {
            this.adminAddress = adminAddress;
            return this;
        }

        public AdminEntityBuilder adminEmail(String adminEmail) {
            this.adminEmail = adminEmail;
            return this;
        }

        public AdminEntityBuilder adminRole(String adminRole) {
            this.adminRole = adminRole;
            return this;
        }

        public AdminEntityBuilder adminPassword(String adminPassword) {
            this.adminPassword = adminPassword;
            return this;
        }

        public AdminEntityBuilder adminDepartment(String adminDepartment) {
            this.adminDepartment = adminDepartment;
            return this;
        }

        public AdminEntityBuilder adminIsActive(Boolean adminIsActive) {
            this.adminIsActive = adminIsActive;
            return this;
        }

        public AdminEntityBuilder adminIsLocked(Boolean adminIsLocked) {
            this.adminIsLocked = adminIsLocked;
            return this;
        }

        public AdminEntity build() {
            AdminEntity entity = new AdminEntity();
            entity.adminId = this.adminId;
            entity.adminFirstName = this.adminFirstName;
            entity.adminLastName = this.adminLastName;
            entity.adminMobileNumber = this.adminMobileNumber;
            entity.adminAddress = this.adminAddress;
            entity.adminEmail = this.adminEmail;
            entity.adminRole = this.adminRole;
            entity.adminPassword = this.adminPassword;
            entity.adminDepartment = this.adminDepartment;
            entity.adminIsActive = this.adminIsActive != null ? this.adminIsActive : true;
            entity.adminIsLocked = this.adminIsLocked != null ? this.adminIsLocked : false;
            return entity;
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAdminId() { return adminId; }
    public void setAdminId(String adminId) { this.adminId = adminId; }

    public String getAdminFirstName() { return adminFirstName; }
    public void setAdminFirstName(String adminFirstName) { this.adminFirstName = adminFirstName; }

    public String getAdminLastName() { return adminLastName; }
    public void setAdminLastName(String adminLastName) { this.adminLastName = adminLastName; }

    public String getAdminMobileNumber() { return adminMobileNumber; }
    public void setAdminMobileNumber(String adminMobileNumber) { this.adminMobileNumber = adminMobileNumber; }

    public String getAdminAddress() { return adminAddress; }
    public void setAdminAddress(String adminAddress) { this.adminAddress = adminAddress; }

    public String getAdminEmail() { return adminEmail; }
    public void setAdminEmail(String adminEmail) { this.adminEmail = adminEmail; }

    public String getAdminRole() { return adminRole; }
    public void setAdminRole(String adminRole) { this.adminRole = adminRole; }

    public String getAdminPassword() { return adminPassword; }
    public void setAdminPassword(String adminPassword) { this.adminPassword = adminPassword; }

    public String getAdminDepartment() { return adminDepartment; }
    public void setAdminDepartment(String adminDepartment) { this.adminDepartment = adminDepartment; }

    public Boolean getAdminIsActive() { return adminIsActive; }
    public void setAdminIsActive(Boolean adminIsActive) { this.adminIsActive = adminIsActive; }

    public Boolean getAdminIsLocked() { return adminIsLocked; }
    public void setAdminIsLocked(Boolean adminIsLocked) { this.adminIsLocked = adminIsLocked; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public LocalDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }
}