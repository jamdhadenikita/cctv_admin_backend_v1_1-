package com.cctv.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "inspections")
public class InspectionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity company;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private DepartmentEntity department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "engineer_id", nullable = false)
    private StaffEntity engineer;

    @Column(name = "inspection_type", nullable = false, length = 20)
    private String inspectionType; // monthly, complaint, other

    @Column(name = "vendor_name", length = 150)
    private String vendorName;

    @Column(name = "contact_person", length = 150)
    private String contactPerson; // bsidField ("Person to Contact")

    @Column(name = "visit_date", nullable = false)
    private LocalDate visitDate;

    @Column(name = "total_cameras")
    private Integer totalCameras = 0;

    @Column(name = "working_count")
    private Integer workingCount = 0;

    @Column(name = "faulty_count")
    private Integer faultyCount = 0;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "signature", columnDefinition = "LONGTEXT")
    private String signature; // base64 PNG


    @Column(name = "approved")
    private Boolean approved = false;

    @Column(name = "approved_by", length = 150)
    private String approvedBy;

    @Column(name = "approved_date")
    private LocalDate approvedDate;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "inspection", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference(value = "inspection-cameras")
    private List<InspectionCameraEntity> cameraChecklist = new ArrayList<>();

    @OneToMany(mappedBy = "inspection", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference(value = "inspection-images")
    private List<InspectionImageEntity> images = new ArrayList<>();

    public InspectionEntity() {}

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void addImage(InspectionImageEntity image) {
        image.setInspection(this);
        this.images.add(image);
    }

    public List<InspectionImageEntity> getImages() { return images; }
    public void setImages(List<InspectionImageEntity> images) { this.images = images; }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public CompanyEntity getCompany() { return company; }
    public void setCompany(CompanyEntity company) { this.company = company; }

    public DepartmentEntity getDepartment() { return department; }
    public void setDepartment(DepartmentEntity department) { this.department = department; }

    public StaffEntity getEngineer() { return engineer; }
    public void setEngineer(StaffEntity engineer) { this.engineer = engineer; }

    public String getInspectionType() { return inspectionType; }
    public void setInspectionType(String inspectionType) { this.inspectionType = inspectionType; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }

    public LocalDate getVisitDate() { return visitDate; }
    public void setVisitDate(LocalDate visitDate) { this.visitDate = visitDate; }

    public Integer getTotalCameras() { return totalCameras; }
    public void setTotalCameras(Integer totalCameras) { this.totalCameras = totalCameras; }

    public Integer getWorkingCount() { return workingCount; }
    public void setWorkingCount(Integer workingCount) { this.workingCount = workingCount; }

    public Integer getFaultyCount() { return faultyCount; }
    public void setFaultyCount(Integer faultyCount) { this.faultyCount = faultyCount; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getSignature() { return signature; }
    public void setSignature(String signature) { this.signature = signature; }


    public Boolean getApproved() { return approved; }
    public void setApproved(Boolean approved) { this.approved = approved; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }

    public LocalDate getApprovedDate() { return approvedDate; }
    public void setApprovedDate(LocalDate approvedDate) { this.approvedDate = approvedDate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<InspectionCameraEntity> getCameraChecklist() { return cameraChecklist; }
    public void setCameraChecklist(List<InspectionCameraEntity> cameraChecklist) { this.cameraChecklist = cameraChecklist; }
}