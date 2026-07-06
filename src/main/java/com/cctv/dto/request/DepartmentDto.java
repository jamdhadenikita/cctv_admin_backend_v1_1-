package com.cctv.dto.request;


public class DepartmentDto {

    private Long id;
    private String deptName;
    private String picId;

    public DepartmentDto() {
    }

    public DepartmentDto(Long id, String deptName, String picId) {
        this.id = id;
        this.deptName = deptName;
        this.picId = picId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getPicId() {
        return picId;
    }

    public void setPicId(String picId) {
        this.picId = picId;
    }
}
