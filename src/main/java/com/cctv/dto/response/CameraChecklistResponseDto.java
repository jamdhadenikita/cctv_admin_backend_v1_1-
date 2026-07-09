package com.cctv.dto.response;

public class CameraChecklistResponseDto {
    private Integer srNo;
    private String cameraName;
    private String cameraType;
    private String working; // "Yes"/"No" for direct display in the cam-table
    private String lensCleaning;
    private String visualOnTv;
    private String focusAngle;
    private String damage;
    private String abnormality;

    public Integer getSrNo() { return srNo; }
    public void setSrNo(Integer srNo) { this.srNo = srNo; }
    public String getCameraName() { return cameraName; }
    public void setCameraName(String cameraName) { this.cameraName = cameraName; }
    public String getCameraType() { return cameraType; }
    public void setCameraType(String cameraType) { this.cameraType = cameraType; }
    public String getWorking() { return working; }
    public void setWorking(String working) { this.working = working; }
    public String getLensCleaning() { return lensCleaning; }
    public void setLensCleaning(String lensCleaning) { this.lensCleaning = lensCleaning; }
    public String getVisualOnTv() { return visualOnTv; }
    public void setVisualOnTv(String visualOnTv) { this.visualOnTv = visualOnTv; }
    public String getFocusAngle() { return focusAngle; }
    public void setFocusAngle(String focusAngle) { this.focusAngle = focusAngle; }
    public String getDamage() { return damage; }
    public void setDamage(String damage) { this.damage = damage; }
    public String getAbnormality() { return abnormality; }
    public void setAbnormality(String abnormality) { this.abnormality = abnormality; }
}