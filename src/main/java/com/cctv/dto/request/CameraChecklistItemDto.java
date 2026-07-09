package com.cctv.dto.request;

public class CameraChecklistItemDto {
    private Long camId;
    private Boolean working; // normalized boolean — frontend must send true/false, not "Yes"/"No"
    private String lensCleaning;
    private String visualOnTv;
    private String focusAngle;
    private String damage;
    private String abnormality;

    public Long getCamId() { return camId; }
    public void setCamId(Long camId) { this.camId = camId; }

    public Boolean getWorking() { return working; }
    public void setWorking(Boolean working) { this.working = working; }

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