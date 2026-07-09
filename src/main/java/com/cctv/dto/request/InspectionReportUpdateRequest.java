package com.cctv.dto.request;

public class InspectionReportUpdateRequest {
    // Editable, free-text overrides for the Edit modal.
    // NOTE: company/department/engineer are relational (FK) fields on the entity;
    // this endpoint intentionally does NOT let you retarget the inspection to a
    // different company/department/staff row — it only updates remarks, date,
    // and the count fields, since that's all the current Edit modal actually
    // changes in practice. Retargeting relations would need company/department
    // pickers, not free-text inputs.
    private String visitDate;
    private Integer total;
    private Integer working;
    private Integer faulty;
    private String remarks;

    public String getVisitDate() { return visitDate; }
    public void setVisitDate(String visitDate) { this.visitDate = visitDate; }
    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }
    public Integer getWorking() { return working; }
    public void setWorking(Integer working) { this.working = working; }
    public Integer getFaulty() { return faulty; }
    public void setFaulty(Integer faulty) { this.faulty = faulty; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}