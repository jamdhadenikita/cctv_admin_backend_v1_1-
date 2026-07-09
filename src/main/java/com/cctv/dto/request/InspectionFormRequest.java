package com.cctv.dto.request;

import java.util.List;

public class InspectionFormRequest {

    private Long companyId;
    private Long departmentId;
    private Long engineerEmpPrimeId; // resolved from session on frontend/auth layer

    private String inspectionType; // monthly / complaint / other
    private String vendorName;
    private String contactPerson;
    private String visitDate; // yyyy-MM-dd

    private String remarks;
    private String signature; // base64 PNG, required for monthly submit

    private List<String> photoPaths; // filenames/paths already uploaded via /upload-images

    private List<CameraChecklistItemDto> cameraDetails;

    // Getters & Setters
    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public Long getEngineerEmpPrimeId() { return engineerEmpPrimeId; }
    public void setEngineerEmpPrimeId(Long engineerEmpPrimeId) { this.engineerEmpPrimeId = engineerEmpPrimeId; }

    public String getInspectionType() { return inspectionType; }
    public void setInspectionType(String inspectionType) { this.inspectionType = inspectionType; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }

    public String getVisitDate() { return visitDate; }
    public void setVisitDate(String visitDate) { this.visitDate = visitDate; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getSignature() { return signature; }
    public void setSignature(String signature) { this.signature = signature; }

    public List<String> getPhotoPaths() { return photoPaths; }
    public void setPhotoPaths(List<String> photoPaths) { this.photoPaths = photoPaths; }

    public List<CameraChecklistItemDto> getCameraDetails() { return cameraDetails; }
    public void setCameraDetails(List<CameraChecklistItemDto> cameraDetails) { this.cameraDetails = cameraDetails; }
}