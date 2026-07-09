package com.cctv.dto.request;

public class CameraDetailDto {

    private Long id;
    private String cameraName;
    private String cameraAngle; // optional - admin form may not collect this yet
    private String cameraType;  // optional - admin form may not collect this yet

    public CameraDetailDto() {}

    public CameraDetailDto(Long id, String cameraName, String cameraAngle, String cameraType) {
        this.id = id;
        this.cameraName = cameraName;
        this.cameraAngle = cameraAngle;
        this.cameraType = cameraType;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCameraName() { return cameraName; }
    public void setCameraName(String cameraName) { this.cameraName = cameraName; }
    public String getCameraAngle() { return cameraAngle; }
    public void setCameraAngle(String cameraAngle) { this.cameraAngle = cameraAngle; }
    public String getCameraType() { return cameraType; }
    public void setCameraType(String cameraType) { this.cameraType = cameraType; }
}