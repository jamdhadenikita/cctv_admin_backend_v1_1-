package com.cctv.dto.response;

import java.util.List;

public class InspectionReportResponse {
    private Long id;
    private String company;
    private String department;
    private String engineer;
    private String vendor;
    private String bsidPic; // contactPerson
    private String date;   // visitDate ISO string
    private Integer total;
    private Integer working;
    private Integer faulty;
    private String remarks;
    private String signature; // base64 PNG
    private Boolean approved;
    private String approvedBy;
    private String approvedDate;
    private List<String> imageUrls;
    private List<CameraChecklistResponseDto> cameraDetails;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getEngineer() { return engineer; }
    public void setEngineer(String engineer) { this.engineer = engineer; }
    public String getVendor() { return vendor; }
    public void setVendor(String vendor) { this.vendor = vendor; }
    public String getBsidPic() { return bsidPic; }
    public void setBsidPic(String bsidPic) { this.bsidPic = bsidPic; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }
    public Integer getWorking() { return working; }
    public void setWorking(Integer working) { this.working = working; }
    public Integer getFaulty() { return faulty; }
    public void setFaulty(Integer faulty) { this.faulty = faulty; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public String getSignature() { return signature; }
    public void setSignature(String signature) { this.signature = signature; }
    public Boolean getApproved() { return approved; }
    public void setApproved(Boolean approved) { this.approved = approved; }
    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }
    public String getApprovedDate() { return approvedDate; }
    public void setApprovedDate(String approvedDate) { this.approvedDate = approvedDate; }
    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
    public List<CameraChecklistResponseDto> getCameraDetails() { return cameraDetails; }
    public void setCameraDetails(List<CameraChecklistResponseDto> cameraDetails) { this.cameraDetails = cameraDetails; }
}