package com.cctv.dto.response;

public class CameraResponseDto {
    private Long camId;
    private String cameraName;
    private String cameraAngle;
    private String cameraType;

    public Long getCamId() { return camId; }
    public void setCamId(Long camId) { this.camId = camId; }

    public String getCameraName() { return cameraName; }
    public void setCameraName(String cameraName) { this.cameraName = cameraName; }

    public String getCameraAngle() { return cameraAngle; }
    public void setCameraAngle(String cameraAngle) { this.cameraAngle = cameraAngle; }

    public String getCameraType() { return cameraType; }
    public void setCameraType(String cameraType) { this.cameraType = cameraType; }
}