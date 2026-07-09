package com.cctv.dto.response;

public class AdminResponseDto {

    private String adminId;
    private String adminFirstName;
    private String adminLastName;
    private String adminMobileNumber;
    private String adminAddress;
    private String adminEmail;
    private String adminRole;
    private String adminDepartment;
    private Boolean adminIsActive;
    private Boolean adminIsLocked;

    public AdminResponseDto() {}

    public AdminResponseDto(String adminId, String adminFirstName, String adminLastName,
                            String adminMobileNumber, String adminAddress, String adminEmail,
                            String adminRole, String adminDepartment,
                            Boolean adminIsActive, Boolean adminIsLocked) {
        this.adminId = adminId;
        this.adminFirstName = adminFirstName;
        this.adminLastName = adminLastName;
        this.adminMobileNumber = adminMobileNumber;
        this.adminAddress = adminAddress;
        this.adminEmail = adminEmail;
        this.adminRole = adminRole;
        this.adminDepartment = adminDepartment;
        this.adminIsActive = adminIsActive;
        this.adminIsLocked = adminIsLocked;
    }

    public static AdminResponseDtoBuilder builder() {
        return new AdminResponseDtoBuilder();
    }

    public static class AdminResponseDtoBuilder {
        private String adminId;
        private String adminFirstName;
        private String adminLastName;
        private String adminMobileNumber;
        private String adminAddress;
        private String adminEmail;
        private String adminRole;
        private String adminDepartment;
        private Boolean adminIsActive;
        private Boolean adminIsLocked;

        public AdminResponseDtoBuilder adminId(String adminId) {
            this.adminId = adminId;
            return this;
        }

        public AdminResponseDtoBuilder adminFirstName(String adminFirstName) {
            this.adminFirstName = adminFirstName;
            return this;
        }

        public AdminResponseDtoBuilder adminLastName(String adminLastName) {
            this.adminLastName = adminLastName;
            return this;
        }

        public AdminResponseDtoBuilder adminMobileNumber(String adminMobileNumber) {
            this.adminMobileNumber = adminMobileNumber;
            return this;
        }

        public AdminResponseDtoBuilder adminAddress(String adminAddress) {
            this.adminAddress = adminAddress;
            return this;
        }

        public AdminResponseDtoBuilder adminEmail(String adminEmail) {
            this.adminEmail = adminEmail;
            return this;
        }

        public AdminResponseDtoBuilder adminRole(String adminRole) {
            this.adminRole = adminRole;
            return this;
        }

        public AdminResponseDtoBuilder adminDepartment(String adminDepartment) {
            this.adminDepartment = adminDepartment;
            return this;
        }

        public AdminResponseDtoBuilder adminIsActive(Boolean adminIsActive) {
            this.adminIsActive = adminIsActive;
            return this;
        }

        public AdminResponseDtoBuilder adminIsLocked(Boolean adminIsLocked) {
            this.adminIsLocked = adminIsLocked;
            return this;
        }

        public AdminResponseDto build() {
            return new AdminResponseDto(adminId, adminFirstName, adminLastName,
                    adminMobileNumber, adminAddress, adminEmail, adminRole,
                    adminDepartment, adminIsActive, adminIsLocked);
        }
    }

    // Getters and Setters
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

    public String getAdminDepartment() { return adminDepartment; }
    public void setAdminDepartment(String adminDepartment) { this.adminDepartment = adminDepartment; }

    public Boolean getAdminIsActive() { return adminIsActive; }
    public void setAdminIsActive(Boolean adminIsActive) { this.adminIsActive = adminIsActive; }

    public Boolean getAdminIsLocked() { return adminIsLocked; }
    public void setAdminIsLocked(Boolean adminIsLocked) { this.adminIsLocked = adminIsLocked; }
}