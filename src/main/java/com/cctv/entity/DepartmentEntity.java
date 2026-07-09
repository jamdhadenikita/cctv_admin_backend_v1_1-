package com.cctv.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "departments")
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "dept_name", nullable = false, length = 150)
    private String deptName;

    @Column(name = "pic_id", length = 100)
    private String picId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    @JsonBackReference
    private CompanyEntity company;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference(value = "department-camera")
    private List<CameraDetailEntity> cameras = new ArrayList<>();

    public DepartmentEntity() {
    }

    public DepartmentEntity(String deptName, String picId) {
        this.deptName = deptName;
        this.picId = picId;
    }


    // ── Camera helpers ──
    public void addCamera(CameraDetailEntity camera) {
        camera.setDepartment(this);
        camera.setCompany(this.company); // keep company-level list in sync
        this.cameras.add(camera);
        if (this.company != null) {
            this.company.getCameraDetails().add(camera);
        }
    }

    public void clearCameras() {
        for (CameraDetailEntity cam : this.cameras) {
            if (this.company != null) {
                this.company.getCameraDetails().remove(cam);
            }
            cam.setDepartment(null);
            cam.setCompany(null);
        }
        this.cameras.clear();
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

    public CompanyEntity getCompany() {
        return company;
    }

    public void setCompany(CompanyEntity company) {
        this.company = company;
    }

    public List<CameraDetailEntity> getCameras() {
        return cameras;
    }

    public void setCameras(List<CameraDetailEntity> cameras) {
        this.cameras = cameras;
    }
}