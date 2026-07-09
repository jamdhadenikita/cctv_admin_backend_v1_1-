package com.cctv.dto.request;

public class IssueRequest {
    private Long companyId;
    private Long departmentId;
    private Long cameraId; // nullable
    private Long reportedByEmpPrimeId;

    private String issueType;
    private String description;
    private String priority;
    private String status;
    private String resolutionRemark;

    // Getters & Setters
    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public Long getCameraId() { return cameraId; }
    public void setCameraId(Long cameraId) { this.cameraId = cameraId; }

    public Long getReportedByEmpPrimeId() { return reportedByEmpPrimeId; }
    public void setReportedByEmpPrimeId(Long reportedByEmpPrimeId) { this.reportedByEmpPrimeId = reportedByEmpPrimeId; }

    public String getIssueType() { return issueType; }
    public void setIssueType(String issueType) { this.issueType = issueType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getResolutionRemark() { return resolutionRemark; }
    public void setResolutionRemark(String resolutionRemark) { this.resolutionRemark = resolutionRemark; }
}