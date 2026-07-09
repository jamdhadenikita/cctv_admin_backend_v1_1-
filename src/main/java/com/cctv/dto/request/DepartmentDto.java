package com.cctv.dto.request;

import java.util.List;

public class DepartmentDto {

    private Long id;
    private String deptName;
    private String picId;
    private List<CameraDetailDto> cameras;

    public DepartmentDto() {
    }

    public DepartmentDto(Long id, String deptName, String picId) {
        this.id = id;
        this.deptName = deptName;
        this.picId = picId;
    }

    public DepartmentDto(Long id, String deptName, String picId, List<CameraDetailDto> cameras) {
        this.id = id;
        this.deptName = deptName;
        this.picId = picId;
        this.cameras = cameras;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public String getPicId() { return picId; }
    public void setPicId(String picId) { this.picId = picId; }
    public List<CameraDetailDto> getCameras() { return cameras; }
    public void setCameras(List<CameraDetailDto> cameras) { this.cameras = cameras; }
}