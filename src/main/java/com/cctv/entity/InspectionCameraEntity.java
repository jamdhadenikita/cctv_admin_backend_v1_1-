package com.cctv.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "inspection_cameras")
public class InspectionCameraEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inspection_id", nullable = false)
    @JsonBackReference(value = "inspection-cameras")
    private InspectionEntity inspection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "camera_id", nullable = false)
    private CameraDetailEntity camera;

    @Column(name = "sr_no")
    private Integer srNo;

    @Column(name = "working", nullable = false)
    private Boolean working; // true/false — normalized boolean, never null at save time

    @Column(name = "lens_cleaning", length = 20)
    private String lensCleaning; // Done / Pending / N/A

    @Column(name = "visual_on_tv", length = 10)
    private String visualOnTv; // Yes / No

    @Column(name = "focus_angle", length = 30)
    private String focusAngle; // Correct / Adjustment Required

    @Column(name = "damage", columnDefinition = "TEXT")
    private String damage;

    @Column(name = "abnormality", columnDefinition = "TEXT")
    private String abnormality;

    public InspectionCameraEntity() {}

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public InspectionEntity getInspection() { return inspection; }
    public void setInspection(InspectionEntity inspection) { this.inspection = inspection; }

    public CameraDetailEntity getCamera() { return camera; }
    public void setCamera(CameraDetailEntity camera) { this.camera = camera; }

    public Integer getSrNo() { return srNo; }
    public void setSrNo(Integer srNo) { this.srNo = srNo; }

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