package com.cctv.service.serviceImpl;


import com.cctv.dto.request.StaffRequestDto;
import com.cctv.dto.request.StaffStatsDto;
import com.cctv.dto.response.StaffResponseDto;
import com.cctv.entity.StaffEntity;
import com.cctv.exceptions.BusinessRuleException;
import com.cctv.exceptions.DuplicateResourceException;
import com.cctv.exceptions.ResourceNotFoundException;
import com.cctv.repository.StaffRepository;
import com.cctv.service.StaffService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class StaffServiceImpl implements StaffService {

    private static final Logger log = LoggerFactory.getLogger(StaffServiceImpl.class);

    private final StaffRepository repository;
    private final PasswordEncoder passwordEncoder;

    public StaffServiceImpl(StaffRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public StaffResponseDto create(StaffRequestDto request) {
        log.info("Creating staff: {} {}", request.getFirstName(), request.getLastName());

        validateBusinessRules(request, null);

        StaffEntity entity = new StaffEntity();
        applyRequestToEntity(request, entity);

        // ===== AUTO-GENERATE EMPLOYEE ID =====
        String empId = generateEmployeeId();
        entity.setEmpId(empId);

        // ===== ENCRYPT PASSWORD =====
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            String encryptedPassword = passwordEncoder.encode(request.getPassword());
            entity.setPassword(encryptedPassword);
        } else {
            throw new BusinessRuleException("Password is required");
        }

        StaffEntity saved = repository.save(entity);
        log.info("Staff created with ID: {}, EmpID: {}", saved.getEmployeePrimeId(), saved.getEmpId());

        return toResponseDto(saved);
    }

    @Override
    public StaffResponseDto update(Long id, StaffRequestDto request) {
        log.info("Updating staff with ID: {}", id);

        StaffEntity entity = getEntityOrThrow(id);
        validateBusinessRules(request, id);

        // Update fields
        entity.setFirstName(request.getFirstName());
        entity.setMiddleName(request.getMiddleName());
        entity.setLastName(request.getLastName());
        entity.setMobile(request.getMobile());
        entity.setEmail(request.getEmail());
        entity.setRole(request.getRole());
        entity.setDob(request.getDob());
        entity.setGender(request.getGender());
        entity.setBloodGroup(request.getBloodGroup());
        entity.setJoiningDate(request.getJoiningDate());
        entity.setStatus(request.getStatus() != null ? request.getStatus() : "Active");
        entity.setAddress(request.getAddress());
        entity.setMobileId(request.getMobileId() != null ? request.getMobileId() : request.getMobile());

        // ===== ENCRYPT PASSWORD IF PROVIDED =====
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            String encryptedPassword = passwordEncoder.encode(request.getPassword());
            entity.setPassword(encryptedPassword);
        }
        // If password is not provided, keep existing encrypted password

        StaffEntity updated = repository.save(entity);
        log.info("Staff updated: {}", updated.getEmployeePrimeId());

        return toResponseDto(updated);
    }

    @Override
    public StaffResponseDto patch(Long id, StaffRequestDto request) {
        log.info("Patching staff with ID: {}", id);

        StaffEntity entity = getEntityOrThrow(id);

        if (request.getFirstName() != null) entity.setFirstName(request.getFirstName());
        if (request.getMiddleName() != null) entity.setMiddleName(request.getMiddleName());
        if (request.getLastName() != null) entity.setLastName(request.getLastName());
        if (request.getMobile() != null) {
            validateMobile(request.getMobile());
            if (!request.getMobile().equals(entity.getMobile())) {
                if (repository.existsByMobile(request.getMobile())) {
                    throw new DuplicateResourceException("Mobile number already exists: " + request.getMobile());
                }
                entity.setMobile(request.getMobile());
            }
        }
        if (request.getEmail() != null) {
            if (!request.getEmail().equals(entity.getEmail())) {
                if (repository.existsByEmail(request.getEmail())) {
                    throw new DuplicateResourceException("Email already exists: " + request.getEmail());
                }
                entity.setEmail(request.getEmail());
            }
        }
        if (request.getRole() != null) entity.setRole(request.getRole());
        if (request.getDob() != null) entity.setDob(request.getDob());
        if (request.getGender() != null) entity.setGender(request.getGender());
        if (request.getBloodGroup() != null) entity.setBloodGroup(request.getBloodGroup());
        if (request.getJoiningDate() != null) entity.setJoiningDate(request.getJoiningDate());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());
        if (request.getAddress() != null) entity.setAddress(request.getAddress());
        if (request.getMobileId() != null) entity.setMobileId(request.getMobileId());

        // ===== ENCRYPT PASSWORD IF PROVIDED =====
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            String encryptedPassword = passwordEncoder.encode(request.getPassword());
            entity.setPassword(encryptedPassword);
        }

        StaffEntity updated = repository.save(entity);
        log.info("Staff patched: {}", updated.getEmployeePrimeId());

        return toResponseDto(updated);
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting staff with ID: {}", id);
        StaffEntity entity = getEntityOrThrow(id);
        repository.delete(entity);
        log.info("Staff deleted: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public StaffResponseDto findById(Long id) {
        log.debug("Finding staff by ID: {}", id);
        return toResponseDto(getEntityOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffResponseDto> findAll(String search, String role, String status) {
        log.debug("Finding staff with search: {}, role: {}, status: {}", search, role, status);

        List<StaffEntity> entities = repository.searchStaff(search, role, status);
        return entities.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public StaffStatsDto getStats() {
        log.debug("Getting staff statistics");

        long total = repository.count();
        long active = repository.countByStatus("Active");
        long inactive = repository.countByStatus("Inactive");
        long engineers = repository.countByRole("Engineer");

        return new StaffStatsDto(total, active, inactive, engineers);
    }

    @Override
    @Transactional(readOnly = true)
    public StaffResponseDto findByEmpId(String empId) {
        log.debug("Finding staff by Emp ID: {}", empId);
        StaffEntity entity = repository.findByEmpId(empId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff not found with Emp ID: " + empId));
        return toResponseDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public StaffResponseDto findByEmail(String email) {
        log.debug("Finding staff by email: {}", email);
        StaffEntity entity = repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Staff not found with email: " + email));
        return toResponseDto(entity);
    }

    // ===== HELPER METHODS =====

    private void validateBusinessRules(StaffRequestDto request, Long excludingId) {
        validateMobile(request.getMobile());

        if (request.getEmail() != null && !request.getEmail().isEmpty()) {
            if (excludingId == null) {
                if (repository.existsByEmail(request.getEmail())) {
                    throw new DuplicateResourceException("Email already exists: " + request.getEmail());
                }
            } else {
                StaffEntity existing = repository.findByEmail(request.getEmail()).orElse(null);
                if (existing != null && !existing.getEmployeePrimeId().equals(excludingId)) {
                    throw new DuplicateResourceException("Email already exists: " + request.getEmail());
                }
            }
        }

        if (request.getMobile() != null && !request.getMobile().isEmpty()) {
            if (excludingId == null) {
                if (repository.existsByMobile(request.getMobile())) {
                    throw new DuplicateResourceException("Mobile number already exists: " + request.getMobile());
                }
            } else {
                StaffEntity existing = repository.findByMobile(request.getMobile()).orElse(null);
                if (existing != null && !existing.getEmployeePrimeId().equals(excludingId)) {
                    throw new DuplicateResourceException("Mobile number already exists: " + request.getMobile());
                }
            }
        }

        if (request.getPassword() != null && request.getPassword().length() < 6) {
            throw new BusinessRuleException("Password must be at least 6 characters long");
        }
    }

    private void validateMobile(String mobile) {
        if (mobile == null || mobile.isEmpty()) {
            throw new BusinessRuleException("Mobile number is required");
        }
        if (!mobile.matches("^[6-9]\\d{9}$")) {
            throw new BusinessRuleException("Mobile number must be a valid 10-digit Indian mobile number");
        }
    }

    private String generateEmployeeId() {
        // Get the latest employee ID
        long count = repository.count();
        String latestEmpId = repository.findAll().stream()
                .map(StaffEntity::getEmpId)
                .max(String::compareTo)
                .orElse("EMP-000");

        // Extract the number part and increment
        String numberPart = latestEmpId.replaceAll("EMP-", "");
        int nextNumber = Integer.parseInt(numberPart) + 1;
        return "EMP-" + String.format("%03d", nextNumber);
    }

    private void applyRequestToEntity(StaffRequestDto request, StaffEntity entity) {
        entity.setFirstName(request.getFirstName());
        entity.setMiddleName(request.getMiddleName());
        entity.setLastName(request.getLastName());
        entity.setMobile(request.getMobile());
        entity.setEmail(request.getEmail());
        entity.setRole(request.getRole());
        entity.setDob(request.getDob());
        entity.setGender(request.getGender());
        entity.setBloodGroup(request.getBloodGroup());
        entity.setJoiningDate(request.getJoiningDate());
        entity.setStatus(request.getStatus() != null ? request.getStatus() : "Active");
        entity.setAddress(request.getAddress());
        entity.setMobileId(request.getMobileId() != null ? request.getMobileId() : request.getMobile());
        // Password is handled separately with encryption
    }

    private StaffEntity getEntityOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Staff not found with ID: {}", id);
                    return new ResourceNotFoundException("Staff not found with ID: " + id);
                });
    }

    private StaffResponseDto toResponseDto(StaffEntity entity) {
        StaffResponseDto dto = new StaffResponseDto();
        dto.setId(entity.getEmployeePrimeId());
        dto.setEmpId(entity.getEmpId());
        dto.setFirstName(entity.getFirstName());
        dto.setMiddleName(entity.getMiddleName());
        dto.setLastName(entity.getLastName());
        dto.setMobile(entity.getMobile());
        dto.setEmail(entity.getEmail());
        dto.setRole(entity.getRole());
        dto.setDob(entity.getDob());
        dto.setGender(entity.getGender());
        dto.setBloodGroup(entity.getBloodGroup());
        dto.setJoiningDate(entity.getJoiningDate());
        dto.setStatus(entity.getStatus());
        dto.setAddress(entity.getAddress());
        dto.setMobileId(entity.getMobileId());
        // Password is NOT returned in response
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}