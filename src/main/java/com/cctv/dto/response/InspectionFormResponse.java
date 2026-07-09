package com.cctv.dto.response;

import java.util.List;

public class InspectionFormResponse {
    private Long inspectionId;
    private String message;
    private int totalCameras;
    private int workingCount;
    private int faultyCount;

    private List<String> imageUrls;

    public Long getInspectionId() { return inspectionId; }
    public void setInspectionId(Long inspectionId) { this.inspectionId = inspectionId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public int getTotalCameras() { return totalCameras; }
    public void setTotalCameras(int totalCameras) { this.totalCameras = totalCameras; }

    public int getWorkingCount() { return workingCount; }
    public void setWorkingCount(int workingCount) { this.workingCount = workingCount; }

    public int getFaultyCount() { return faultyCount; }
    public void setFaultyCount(int faultyCount) { this.faultyCount = faultyCount; }


    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
}