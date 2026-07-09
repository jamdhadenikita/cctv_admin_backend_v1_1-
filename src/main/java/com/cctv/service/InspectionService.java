package com.cctv.service;

import com.cctv.dto.request.InspectionFormRequest;
import com.cctv.dto.request.InspectionReportUpdateRequest;
import com.cctv.dto.request.IssueRequest;
import com.cctv.dto.response.*;
import com.cctv.entity.InspectionImageEntity;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface InspectionService {

    List<CompanyListResponse> getAllCompaniesWithDepartments();

    List<CameraResponseDto> getCamerasByDepartment(Long departmentId);

    LastVisitResponse getLastVisit(Long departmentId);

    InspectionFormResponse submitInspection(InspectionFormRequest request, List<MultipartFile> images);

    InspectionImageEntity getImage(Long imageId);

    IssueResponse createIssue(IssueRequest request);

    List<IssueResponse> getIssuesByDepartment(Long departmentId);

    void deleteIssue(Long issueId);

    List<InspectionReportResponse> getAllReports();

    InspectionReportResponse getReportById(Long id);

    InspectionReportResponse updateReport(Long id, InspectionReportUpdateRequest request);

    void deleteReport(Long id);

    InspectionReportResponse approveReport(Long id, String approvedBy);

    List<IssueResponse> getAllIssues();

    IssueResponse approveIssue(Long id, String approvedBy);
}