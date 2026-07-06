package com.cctv.dto.request;

public class CameraDetailDto {

    private Long id;
    private String cameraName;
    private Integer cameraCount;

    public CameraDetailDto() {
    }

    public CameraDetailDto(Long id, String cameraName, Integer cameraCount) {
        this.id = id;
        this.cameraName = cameraName;
        this.cameraCount = cameraCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCameraName() {
        return cameraName;
    }

    public void setCameraName(String cameraName) {
        this.cameraName = cameraName;
    }

    public Integer getCameraCount() {
        return cameraCount;
    }

    public void setCameraCount(Integer cameraCount) {
        this.cameraCount = cameraCount;
    }
}