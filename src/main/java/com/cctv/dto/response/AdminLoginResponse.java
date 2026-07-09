package com.cctv.dto.response;

public class AdminLoginResponse {
    private String message;
    private String mobile;
    private String adminId;
    private String role;
    private String firstName;
    private String lastName;

    public AdminLoginResponse() {}

    public AdminLoginResponse(String message, String mobile, String adminId,
                              String role, String firstName, String lastName) {
        this.message = message;
        this.mobile = mobile;
        this.adminId = adminId;
        this.role = role;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getters and Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getAdminId() { return adminId; }
    public void setAdminId(String adminId) { this.adminId = adminId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
}