package com.cctv.dto.request;

public class AdminRequestDto {

    private String adminFirstName;
    private String adminLastName;
    private String adminMobileNumber;
    private String adminAddress;
    private String adminEmail;
    private String adminRole;
    private String adminPassword;
    private String adminDepartment;

    public AdminRequestDto() {}

    public AdminRequestDto(String adminFirstName, String adminLastName, String adminMobileNumber,
                           String adminAddress, String adminEmail, String adminRole,
                           String adminPassword, String adminDepartment) {
        this.adminFirstName = adminFirstName;
        this.adminLastName = adminLastName;
        this.adminMobileNumber = adminMobileNumber;
        this.adminAddress = adminAddress;
        this.adminEmail = adminEmail;
        this.adminRole = adminRole;
        this.adminPassword = adminPassword;
        this.adminDepartment = adminDepartment;
    }

    public static AdminRequestDtoBuilder builder() {
        return new AdminRequestDtoBuilder();
    }

    public static class AdminRequestDtoBuilder {
        private String adminFirstName;
        private String adminLastName;
        private String adminMobileNumber;
        private String adminAddress;
        private String adminEmail;
        private String adminRole;
        private String adminPassword;
        private String adminDepartment;

        public AdminRequestDtoBuilder adminFirstName(String adminFirstName) {
            this.adminFirstName = adminFirstName;
            return this;
        }

        public AdminRequestDtoBuilder adminLastName(String adminLastName) {
            this.adminLastName = adminLastName;
            return this;
        }

        public AdminRequestDtoBuilder adminMobileNumber(String adminMobileNumber) {
            this.adminMobileNumber = adminMobileNumber;
            return this;
        }

        public AdminRequestDtoBuilder adminAddress(String adminAddress) {
            this.adminAddress = adminAddress;
            return this;
        }

        public AdminRequestDtoBuilder adminEmail(String adminEmail) {
            this.adminEmail = adminEmail;
            return this;
        }

        public AdminRequestDtoBuilder adminRole(String adminRole) {
            this.adminRole = adminRole;
            return this;
        }

        public AdminRequestDtoBuilder adminPassword(String adminPassword) {
            this.adminPassword = adminPassword;
            return this;
        }

        public AdminRequestDtoBuilder adminDepartment(String adminDepartment) {
            this.adminDepartment = adminDepartment;
            return this;
        }

        public AdminRequestDto build() {
            return new AdminRequestDto(adminFirstName, adminLastName, adminMobileNumber,
                    adminAddress, adminEmail, adminRole, adminPassword, adminDepartment);
        }
    }

    // Getters and Setters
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
}