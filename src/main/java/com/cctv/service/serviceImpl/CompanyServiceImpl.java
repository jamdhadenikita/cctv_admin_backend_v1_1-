package com.cctv.service.serviceImpl;

import com.cctv.dto.request.CameraDetailDto;
import com.cctv.dto.request.CompanyRequestDto;
import com.cctv.dto.request.CompanyStatsDto;
import com.cctv.dto.request.DepartmentDto;
import com.cctv.dto.response.CompanyResponseDto;
import com.cctv.entity.CameraDetailEntity;
import com.cctv.entity.CompanyEntity;
import com.cctv.entity.DepartmentEntity;
import com.cctv.exceptions.BusinessRuleException;
import com.cctv.exceptions.DuplicateResourceException;
import com.cctv.exceptions.ResourceNotFoundException;
import com.cctv.repository.CompanyRepository;
import com.cctv.service.CompanyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@Transactional
public class CompanyServiceImpl implements CompanyService {

    private static final Logger log = LoggerFactory.getLogger(CompanyServiceImpl.class);

    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[6-9]\\d{9}$");
    private static final int WARRANTY_EXPIRING_SOON_DAYS = 30;

    private final CompanyRepository repository;

    public CompanyServiceImpl(CompanyRepository repository) {
        this.repository = repository;
    }

    // ──────────────────────────────────────────────────────────
    //                        CREATE
    // ──────────────────────────────────────────────────────────
    @Override
    public CompanyResponseDto create(CompanyRequestDto req) {
        log.info("Creating company: name='{}', mobile='{}'", req.getCompanyName(), req.getMobileNumber());

        validateBusinessRules(req, null);

        CompanyEntity company = new CompanyEntity();
        applyRequestToEntity(req, company);
        CompanyEntity saved = repository.save(company);

        log.info("Company created → companyId: {}, name: '{}'", saved.getCompanyId(), saved.getCompanyName());
        return toResponseDto(saved);
    }

    // ──────────────────────────────────────────────────────────
    //                         READ
    // ──────────────────────────────────────────────────────────
    @Override
    @Transactional(readOnly = true)
    public List<CompanyResponseDto> findAll(String search, String amcStatus, String warrantyStatus) {
        log.debug("Fetching companies → search='{}', amcStatus='{}', warrantyStatus='{}'",
                search, amcStatus, warrantyStatus);

        List<CompanyEntity> companies = repository.search(search);
        List<CompanyResponseDto> result = companies.stream()
                .map(this::toResponseDto)
                .filter(c -> matchesAmcFilter(c, amcStatus))
                .filter(c -> matchesWarrantyFilter(c, warrantyStatus))
                .collect(Collectors.toList());

        log.debug("Found {} companies matching filters", result.size());
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyResponseDto findById(Long id) {
        log.debug("Fetching company by id: {}", id);
        return toResponseDto(getEntityOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyStatsDto getStats() {
        log.debug("Computing dashboard stats");
        List<CompanyResponseDto> all = findAll(null, null, null);

        long totalCameras = all.stream()
                .mapToLong(c -> c.getTotalCameras() == null ? 0L : c.getTotalCameras())
                .sum();
        long amcActive = all.stream().filter(c -> "Active".equals(c.getAmcStatus())).count();
        long amcExpired = all.stream().filter(c -> "Expired".equals(c.getAmcStatus())).count();
        long warrantySoon = all.stream().filter(c -> "Expiring Soon".equals(c.getWarrantyStatus())).count();

        log.debug("Stats → total: {}, cameras: {}, amcActive: {}, amcExpired: {}, warrantySoon: {}",
                all.size(), totalCameras, amcActive, amcExpired, warrantySoon);

        return new CompanyStatsDto(all.size(), totalCameras, amcActive, amcExpired, warrantySoon);
    }

    // ──────────────────────────────────────────────────────────
    //                     UPDATE (PUT)
    // ──────────────────────────────────────────────────────────
    @Override
    public CompanyResponseDto update(Long id, CompanyRequestDto req) {
        log.info("Full update for companyId: {}", id);

        CompanyEntity company = getEntityOrThrow(id);
        validateBusinessRules(req, id);
        applyRequestToEntity(req, company);
        CompanyEntity saved = repository.save(company);

        log.info("Company updated → companyId: {}", saved.getCompanyId());
        return toResponseDto(saved);
    }

    // ──────────────────────────────────────────────────────────
    //                   PATCH (partial)
    // ──────────────────────────────────────────────────────────
    @Override
    public CompanyResponseDto patch(Long id, CompanyRequestDto req) {
        log.info("Partial patch for companyId: {}", id);

        CompanyEntity company = getEntityOrThrow(id);

        // Business rule: duplicate mobile check only if mobile is being changed
        if (req.getMobileNumber() != null && !req.getMobileNumber().equals(company.getMobileNumber())) {
            validateMobileNumber(req.getMobileNumber());
            rejectIfDuplicateMobile(req.getMobileNumber(), id);
            company.setMobileNumber(req.getMobileNumber());
        }

        if (req.getCompanyName() != null) company.setCompanyName(req.getCompanyName());
        if (req.getContactPerson() != null) company.setContactPerson(req.getContactPerson());
        if (req.getEmail() != null) company.setEmail(req.getEmail());
        if (req.getAddress() != null) company.setAddress(req.getAddress());
        if (req.getAmcStartDate() != null) company.setAmcStartDate(req.getAmcStartDate());
        if (req.getAmcEndDate() != null) company.setAmcEndDate(req.getAmcEndDate());
        if (req.getAmcAmount() != null) company.setAmcAmount(req.getAmcAmount());
        if (req.getWarrantyStartDate() != null) company.setWarrantyStartDate(req.getWarrantyStartDate());
        if (req.getWarrantyEndDate() != null) company.setWarrantyEndDate(req.getWarrantyEndDate());
        if (req.getVendorName() != null) company.setVendorName(req.getVendorName());
        if (req.getNotes() != null) company.setNotes(req.getNotes());

        // Re-validate date ranges using the (possibly merged) final values
        validateDateRanges(company.getAmcStartDate(), company.getAmcEndDate(),
                company.getWarrantyStartDate(), company.getWarrantyEndDate());

        // Departments (+ nested cameras) are replaced together, since cameras
        // now live inside each department, not as a separate top-level list.
        if (req.getDepartments() != null) {
            validateNoDuplicatePicIds(req.getDepartments());
            company.clearCameraDetails();
            company.clearDepartments();

            for (DepartmentDto d : req.getDepartments()) {
                DepartmentEntity deptEntity = new DepartmentEntity(d.getDeptName(), d.getPicId());
                company.addDepartment(deptEntity);

                if (d.getCameras() != null) {
                    for (CameraDetailDto camDto : d.getCameras()) {
                        if (camDto.getCameraName() == null || camDto.getCameraName().isBlank()) {
                            log.warn("Skipping camera with blank name under department '{}' (companyId={})",
                                    d.getDeptName(), id);
                            continue;
                        }
                        CameraDetailEntity camEntity = new CameraDetailEntity();
                        camEntity.setCameraName(camDto.getCameraName());
                        camEntity.setCameraAngle(camDto.getCameraAngle());
                        camEntity.setCameraType(camDto.getCameraType());
                        deptEntity.addCamera(camEntity);
                    }
                }
            }
            log.debug("companyId {} → departments+cameras replaced, dept count: {}", id, req.getDepartments().size());
        }

        CompanyEntity saved = repository.save(company);
        log.info("Company patched → companyId: {}", saved.getCompanyId());
        return toResponseDto(saved);
    }

    // ──────────────────────────────────────────────────────────
    //                        DELETE
    // ──────────────────────────────────────────────────────────
    @Override
    public void delete(Long id) {
        log.info("Deleting companyId: {}", id);
        CompanyEntity company = getEntityOrThrow(id);
        repository.delete(company);
        log.info("Company deleted → companyId: {}", id);
    }

    // ──────────────────────────────────────────────────────────
    //                DEPARTMENTS LOOKUP
    // ──────────────────────────────────────────────────────────
    @Override
    @Transactional(readOnly = true)
    public List<DepartmentDto> getDepartmentsByCompanyId(Long companyId) {
        log.debug("Fetching departments for companyId: {}", companyId);
        CompanyEntity company = getEntityOrThrow(companyId);
        List<DepartmentDto> departments = company.getDepartments().stream()
                .map(d -> new DepartmentDto(d.getId(), d.getDeptName(), d.getPicId()))
                .collect(Collectors.toList());
        log.debug("companyId {} has {} departments", companyId, departments.size());
        return departments;
    }

    // ──────────────────────────────────────────────────────────
    //                    BUSINESS RULES
    // ──────────────────────────────────────────────────────────

    private void validateBusinessRules(CompanyRequestDto req, Long excludingCompanyId) {
        if (req.getMobileNumber() != null && !req.getMobileNumber().isBlank()) {
            validateMobileNumber(req.getMobileNumber());
            rejectIfDuplicateMobile(req.getMobileNumber(), excludingCompanyId);
        }

        rejectIfDuplicateCompanyName(req.getCompanyName(), excludingCompanyId);

        validateDateRanges(req.getAmcStartDate(), req.getAmcEndDate(),
                req.getWarrantyStartDate(), req.getWarrantyEndDate());

        if (req.getDepartments() != null) {
            validateNoDuplicatePicIds(req.getDepartments());
        }
    }

    private void validateMobileNumber(String mobile) {
        if (!MOBILE_PATTERN.matcher(mobile).matches()) {
            log.warn("Rejected invalid mobile_number format: '{}'", mobile);
            throw new BusinessRuleException("mobile_number must be a valid 10-digit Indian mobile number");
        }
    }

    private void rejectIfDuplicateMobile(String mobile, Long excludingCompanyId) {
        boolean exists = repository.search(mobile).stream()
                .anyMatch(c -> mobile.equals(c.getMobileNumber())
                        && (excludingCompanyId == null || !c.getCompanyId().equals(excludingCompanyId)));
        if (exists) {
            log.warn("Rejected duplicate mobile_number: '{}'", mobile);
            throw new DuplicateResourceException("A company with mobile_number '" + mobile + "' already exists");
        }
    }

    private void rejectIfDuplicateCompanyName(String companyName, Long excludingCompanyId) {
        if (companyName == null) return;
        boolean exists = repository.search(companyName).stream()
                .anyMatch(c -> companyName.equalsIgnoreCase(c.getCompanyName())
                        && (excludingCompanyId == null || !c.getCompanyId().equals(excludingCompanyId)));
        if (exists) {
            log.warn("Rejected duplicate company_name: '{}'", companyName);
            throw new DuplicateResourceException("A company named '" + companyName + "' already exists");
        }
    }

    private void validateDateRanges(LocalDate amcStart, LocalDate amcEnd,
                                    LocalDate warrantyStart, LocalDate warrantyEnd) {
        if (amcStart != null && amcEnd != null && amcEnd.isBefore(amcStart)) {
            log.warn("Rejected invalid AMC range: start={}, end={}", amcStart, amcEnd);
            throw new BusinessRuleException("amc_end_date cannot be before amc_start_date");
        }
        if (warrantyStart != null && warrantyEnd != null && warrantyEnd.isBefore(warrantyStart)) {
            log.warn("Rejected invalid warranty range: start={}, end={}", warrantyStart, warrantyEnd);
            throw new BusinessRuleException("warranty_end_date cannot be before warranty_start_date");
        }
    }

    private void validateNoDuplicatePicIds(List<DepartmentDto> departments) {
        Set<String> seen = new HashSet<>();
        for (DepartmentDto d : departments) {
            if (d.getPicId() == null || d.getPicId().isBlank()) continue;
            if (!seen.add(d.getPicId().trim().toLowerCase())) {
                log.warn("Rejected duplicate pic_id within company: '{}'", d.getPicId());
                throw new BusinessRuleException("Duplicate pic_id within the same company: " + d.getPicId());
            }
        }
    }

    private boolean matchesAmcFilter(CompanyResponseDto c, String amcStatus) {
        return amcStatus == null || amcStatus.isBlank() || amcStatus.equalsIgnoreCase(c.getAmcStatus());
    }

    private boolean matchesWarrantyFilter(CompanyResponseDto c, String warrantyStatus) {
        return warrantyStatus == null || warrantyStatus.isBlank()
                || warrantyStatus.equalsIgnoreCase(c.getWarrantyStatus());
    }

    // ──────────────────────────────────────────────────────────
    //                        HELPERS
    // ──────────────────────────────────────────────────────────
    private CompanyEntity getEntityOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Company not found for id: {}", id);
                    return new ResourceNotFoundException("Company not found with id: " + id);
                });
    }

    /**
     * Applies all scalar fields + rebuilds departments and their nested cameras.
     * Cameras are always created via department.addCamera(...) so that both the
     * department-side list and the company-level derived cameraDetails list
     * stay in sync (see DepartmentEntity.addCamera / CompanyEntity.addCameraDetail).
     */
    private void applyRequestToEntity(CompanyRequestDto req, CompanyEntity company) {
        company.setCompanyName(req.getCompanyName());
        company.setContactPerson(req.getContactPerson());
        company.setMobileNumber(req.getMobileNumber());
        company.setEmail(req.getEmail());
        company.setAddress(req.getAddress());
        company.setAmcStartDate(req.getAmcStartDate());
        company.setAmcEndDate(req.getAmcEndDate());
        company.setAmcAmount(req.getAmcAmount());
        company.setWarrantyStartDate(req.getWarrantyStartDate());
        company.setWarrantyEndDate(req.getWarrantyEndDate());
        company.setVendorName(req.getVendorName());
        company.setNotes(req.getNotes());

        company.clearCameraDetails(); // clear derived list first (safety, avoids stale refs)
        company.clearDepartments();

        if (req.getDepartments() != null) {
            for (DepartmentDto d : req.getDepartments()) {
                if (d.getDeptName() == null || d.getDeptName().isBlank()) {
                    log.warn("Skipping department with blank name for company '{}'", req.getCompanyName());
                    continue;
                }

                DepartmentEntity deptEntity = new DepartmentEntity(d.getDeptName(), d.getPicId());
                company.addDepartment(deptEntity); // links dept -> company first

                if (d.getCameras() != null) {
                    for (CameraDetailDto camDto : d.getCameras()) {
                        if (camDto.getCameraName() == null || camDto.getCameraName().isBlank()) {
                            log.warn("Skipping camera with blank name under department '{}'", d.getDeptName());
                            continue;
                        }
                        CameraDetailEntity camEntity = new CameraDetailEntity();
                        camEntity.setCameraName(camDto.getCameraName());
                        camEntity.setCameraAngle(camDto.getCameraAngle());
                        camEntity.setCameraType(camDto.getCameraType());
                        deptEntity.addCamera(camEntity); // links camera -> dept + company
                    }
                }
            }
        }
    }

    private CompanyResponseDto toResponseDto(CompanyEntity c) {
        List<DepartmentDto> depts = c.getDepartments().stream()
                .map(d -> {
                    List<CameraDetailDto> camDtos = d.getCameras().stream()
                            .map(cam -> new CameraDetailDto(cam.getId(), cam.getCameraName(),
                                    cam.getCameraAngle(), cam.getCameraType()))
                            .collect(Collectors.toList());
                    return new DepartmentDto(d.getId(), d.getDeptName(), d.getPicId(), camDtos);
                })
                .collect(Collectors.toList());

        int totalCameras = depts.stream()
                .mapToInt(d -> d.getCameras() == null ? 0 : d.getCameras().size())
                .sum();

        CompanyResponseDto dto = new CompanyResponseDto();
        dto.setCompanyId(c.getCompanyId());
        dto.setCompanyName(c.getCompanyName());
        dto.setContactPerson(c.getContactPerson());
        dto.setMobileNumber(c.getMobileNumber());
        dto.setEmail(c.getEmail());
        dto.setAddress(c.getAddress());
        dto.setAmcStartDate(c.getAmcStartDate());
        dto.setAmcEndDate(c.getAmcEndDate());
        dto.setAmcAmount(c.getAmcAmount());
        dto.setAmcStatus(computeAmcStatus(c));
        dto.setWarrantyStartDate(c.getWarrantyStartDate());
        dto.setWarrantyEndDate(c.getWarrantyEndDate());
        dto.setVendorName(c.getVendorName());
        dto.setWarrantyStatus(computeWarrantyStatus(c));
        dto.setNotes(c.getNotes());
        dto.setDepartments(depts);
        dto.setTotalCameras(totalCameras);
        dto.setCreatedAt(c.getCreatedAt());
        dto.setUpdatedAt(c.getUpdatedAt());
        return dto;
    }

    private String computeAmcStatus(CompanyEntity c) {
        if (c.getAmcEndDate() == null) return "No AMC";
        return !c.getAmcEndDate().isBefore(LocalDate.now()) ? "Active" : "Expired";
    }

    private String computeWarrantyStatus(CompanyEntity c) {
        if (c.getWarrantyEndDate() == null) return "N/A";
        long totalDays = ChronoUnit.DAYS.between(LocalDate.now(), c.getWarrantyEndDate());
        if (totalDays < 0) return "Expired";
        if (totalDays <= WARRANTY_EXPIRING_SOON_DAYS) return "Expiring Soon";
        return "Active";
    }
}