package com.cctv.dto.response;

import java.util.List;

public class CompanyListResponse {
    private Long clientId;
    private String clientName;
    private List<DepartmentSummaryDto> clientDepartments;

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public List<DepartmentSummaryDto> getClientDepartments() { return clientDepartments; }
    public void setClientDepartments(List<DepartmentSummaryDto> clientDepartments) { this.clientDepartments = clientDepartments; }
}