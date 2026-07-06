package com.cctv.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Used for both POST (create) and PUT (full replace).
 * For PATCH, every field is treated as optional - only non-null fields are applied.
 */
public class CompanyRequestDto {


    private String companyName;
    private String contactPerson;
    private String mobileNumber;
    private String email;
    private String address;
    private LocalDate amcStartDate;
    private LocalDate amcEndDate;
    private BigDecimal amcAmount;
    private LocalDate warrantyStartDate;
    private LocalDate warrantyEndDate;
    private String vendorName;
    private String notes;


    private List<DepartmentDto> departments;


    private List<CameraDetailDto> cameraDetails;

    public CompanyRequestDto() {
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getAmcStartDate() {
        return amcStartDate;
    }

    public void setAmcStartDate(LocalDate amcStartDate) {
        this.amcStartDate = amcStartDate;
    }

    public LocalDate getAmcEndDate() {
        return amcEndDate;
    }

    public void setAmcEndDate(LocalDate amcEndDate) {
        this.amcEndDate = amcEndDate;
    }

    public BigDecimal getAmcAmount() {
        return amcAmount;
    }

    public void setAmcAmount(BigDecimal amcAmount) {
        this.amcAmount = amcAmount;
    }

    public LocalDate getWarrantyStartDate() {
        return warrantyStartDate;
    }

    public void setWarrantyStartDate(LocalDate warrantyStartDate) {
        this.warrantyStartDate = warrantyStartDate;
    }

    public LocalDate getWarrantyEndDate() {
        return warrantyEndDate;
    }

    public void setWarrantyEndDate(LocalDate warrantyEndDate) {
        this.warrantyEndDate = warrantyEndDate;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<DepartmentDto> getDepartments() {
        return departments;
    }

    public void setDepartments(List<DepartmentDto> departments) {
        this.departments = departments;
    }

    public List<CameraDetailDto> getCameraDetails() {
        return cameraDetails;
    }

    public void setCameraDetails(List<CameraDetailDto> cameraDetails) {
        this.cameraDetails = cameraDetails;
    }
}