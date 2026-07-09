package com.cctv.dto.response;

public class DepartmentSummaryDto {
    private Long depId;
    private String depName;
    private String picId;
    private long totalCamera; // live count from camera_details, not stored on department

    public Long getDepId() { return depId; }
    public void setDepId(Long depId) { this.depId = depId; }

    public String getDepName() { return depName; }
    public void setDepName(String depName) { this.depName = depName; }

    public String getPicId() { return picId; }
    public void setPicId(String picId) { this.picId = picId; }

    public long getTotalCamera() { return totalCamera; }
    public void setTotalCamera(long totalCamera) { this.totalCamera = totalCamera; }
}