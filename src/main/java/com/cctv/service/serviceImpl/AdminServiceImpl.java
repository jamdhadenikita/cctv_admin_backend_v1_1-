package com.cctv.service.serviceImpl;

import com.cctv.dto.request.AdminRequestDto;
import com.cctv.dto.response.AdminResponseDto;
import com.cctv.entity.AdminEntity;
import com.cctv.repository.AdminRepository;
import com.cctv.service.AdminService;
import com.cctv.utils.AdminIdGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private static final Logger logger = LoggerFactory.getLogger(AdminServiceImpl.class);

    private final AdminRepository adminRepository;
    private final AdminIdGenerator adminIdGenerator;
    private final PasswordEncoder passwordEncoder;

    public AdminServiceImpl(AdminRepository adminRepository,
                            AdminIdGenerator adminIdGenerator,
                            PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.adminIdGenerator = adminIdGenerator;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public AdminResponseDto createAdmin(AdminRequestDto dto) {
        logger.info("Creating new admin: {} {}", dto.getAdminFirstName(), dto.getAdminLastName());

        if (dto.getAdminFirstName() == null || dto.getAdminFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("First name is required");
        }
        if (dto.getAdminRole() == null || dto.getAdminRole().trim().isEmpty()) {
            throw new IllegalArgumentException("Role is required");
        }
        if (dto.getAdminPassword() == null || dto.getAdminPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }
        if (dto.getAdminPassword().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }

        if (dto.getAdminMobileNumber() != null &&
                adminRepository.existsByAdminMobileNumber(dto.getAdminMobileNumber())) {
            throw new IllegalArgumentException("Mobile number already in use");
        }

        if (dto.getAdminEmail() != null &&
                adminRepository.existsByAdminEmail(dto.getAdminEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        String uniqueAdminId = adminIdGenerator.generateUniqueAdminId();

        AdminEntity entity = AdminEntity.builder()
                .adminId(uniqueAdminId)
                .adminFirstName(dto.getAdminFirstName().trim())
                .adminLastName(dto.getAdminLastName() != null ? dto.getAdminLastName().trim() : null)
                .adminMobileNumber(dto.getAdminMobileNumber() != null ? dto.getAdminMobileNumber().trim() : null)
                .adminAddress(dto.getAdminAddress() != null ? dto.getAdminAddress().trim() : null)
                .adminEmail(dto.getAdminEmail() != null ? dto.getAdminEmail().trim() : null)
                .adminRole(dto.getAdminRole().trim())
                .adminPassword(passwordEncoder.encode(dto.getAdminPassword()))
                .adminDepartment(dto.getAdminDepartment() != null ? dto.getAdminDepartment().trim() : null)
                .adminIsActive(true)
                .adminIsLocked(false)
                .build();

        AdminEntity saved = adminRepository.save(entity);
        logger.info("Admin created successfully with adminId: {}", saved.getAdminId());

        return mapToResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AdminResponseDto getAdminByAdminId(String adminId) {
        logger.info("Fetching admin with adminId: {}", adminId);
        AdminEntity entity = adminRepository.findByAdminId(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + adminId));
        return mapToResponseDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public AdminResponseDto getAdminByMobile(String mobile) {
        logger.info("Fetching admin with mobile: {}", mobile);
        AdminEntity entity = adminRepository.findByAdminMobileNumber(mobile)
                .orElseThrow(() -> new RuntimeException("Admin not found with mobile: " + mobile));
        return mapToResponseDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public AdminResponseDto getAdminByEmail(String email) {
        logger.info("Fetching admin with email: {}", email);
        AdminEntity entity = adminRepository.findByAdminEmail(email)
                .orElseThrow(() -> new RuntimeException("Admin not found with email: " + email));
        return mapToResponseDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminResponseDto> getAllAdmins() {
        logger.info("Fetching all admins");
        return adminRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminResponseDto> searchAdmins(String search, String role, Boolean isActive) {
        logger.info("Searching admins with search: {}, role: {}, isActive: {}", search, role, isActive);
        return adminRepository.searchAdmins(search, role, isActive).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AdminResponseDto updateAdmin(String adminId, AdminRequestDto dto) {
        logger.info("Full update requested for adminId: {}", adminId);
        AdminEntity entity = adminRepository.findByAdminId(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + adminId));

        if (dto.getAdminFirstName() != null) {
            entity.setAdminFirstName(dto.getAdminFirstName().trim());
        }
        if (dto.getAdminLastName() != null) {
            entity.setAdminLastName(dto.getAdminLastName().trim());
        }

        if (dto.getAdminMobileNumber() != null) {
            if (!dto.getAdminMobileNumber().equals(entity.getAdminMobileNumber()) &&
                    adminRepository.existsByAdminMobileNumber(dto.getAdminMobileNumber())) {
                throw new IllegalArgumentException("Mobile number already in use");
            }
            entity.setAdminMobileNumber(dto.getAdminMobileNumber().trim());
        }

        if (dto.getAdminEmail() != null) {
            if (!dto.getAdminEmail().equals(entity.getAdminEmail()) &&
                    adminRepository.existsByAdminEmail(dto.getAdminEmail())) {
                throw new IllegalArgumentException("Email already in use");
            }
            entity.setAdminEmail(dto.getAdminEmail().trim());
        }

        if (dto.getAdminAddress() != null) {
            entity.setAdminAddress(dto.getAdminAddress().trim());
        }
        if (dto.getAdminRole() != null) {
            entity.setAdminRole(dto.getAdminRole().trim());
        }
        if (dto.getAdminDepartment() != null) {
            entity.setAdminDepartment(dto.getAdminDepartment().trim());
        }

        if (dto.getAdminPassword() != null && !dto.getAdminPassword().isEmpty()) {
            if (dto.getAdminPassword().length() < 6) {
                throw new IllegalArgumentException("Password must be at least 6 characters");
            }
            entity.setAdminPassword(passwordEncoder.encode(dto.getAdminPassword()));
        }

        AdminEntity saved = adminRepository.save(entity);
        logger.info("Admin fully updated: {}", adminId);
        return mapToResponseDto(saved);
    }

    @Override
    @Transactional
    public AdminResponseDto patchAdmin(String adminId, AdminRequestDto dto) {
        logger.info("Partial update (PATCH) requested for adminId: {}", adminId);
        AdminEntity entity = adminRepository.findByAdminId(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + adminId));

        boolean changed = false;

        if (dto.getAdminFirstName() != null) {
            entity.setAdminFirstName(dto.getAdminFirstName().trim());
            changed = true;
        }
        if (dto.getAdminLastName() != null) {
            entity.setAdminLastName(dto.getAdminLastName().trim());
            changed = true;
        }
        if (dto.getAdminMobileNumber() != null) {
            if (!dto.getAdminMobileNumber().equals(entity.getAdminMobileNumber()) &&
                    adminRepository.existsByAdminMobileNumber(dto.getAdminMobileNumber())) {
                throw new IllegalArgumentException("Mobile number already in use");
            }
            entity.setAdminMobileNumber(dto.getAdminMobileNumber().trim());
            changed = true;
        }
        if (dto.getAdminEmail() != null) {
            if (!dto.getAdminEmail().equals(entity.getAdminEmail()) &&
                    adminRepository.existsByAdminEmail(dto.getAdminEmail())) {
                throw new IllegalArgumentException("Email already in use");
            }
            entity.setAdminEmail(dto.getAdminEmail().trim());
            changed = true;
        }
        if (dto.getAdminAddress() != null) {
            entity.setAdminAddress(dto.getAdminAddress().trim());
            changed = true;
        }
        if (dto.getAdminRole() != null) {
            entity.setAdminRole(dto.getAdminRole().trim());
            changed = true;
        }
        if (dto.getAdminDepartment() != null) {
            entity.setAdminDepartment(dto.getAdminDepartment().trim());
            changed = true;
        }
        if (dto.getAdminPassword() != null && !dto.getAdminPassword().isEmpty()) {
            if (dto.getAdminPassword().length() < 6) {
                throw new IllegalArgumentException("Password must be at least 6 characters");
            }
            entity.setAdminPassword(passwordEncoder.encode(dto.getAdminPassword()));
            changed = true;
        }

        if (!changed) {
            logger.info("No fields changed for PATCH on adminId: {}", adminId);
            return mapToResponseDto(entity);
        }

        AdminEntity saved = adminRepository.save(entity);
        logger.info("Admin partially updated: {}", adminId);
        return mapToResponseDto(saved);
    }

    @Override
    @Transactional
    public void deleteAdmin(String adminId) {
        logger.info("Deleting admin with adminId: {}", adminId);
        AdminEntity entity = adminRepository.findByAdminId(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + adminId));

        // Prevent deleting the last SUPER_ADMIN
        if ("SUPER_ADMIN".equals(entity.getAdminRole())) {
            long superAdminCount = adminRepository.countByAdminRole("SUPER_ADMIN");
            if (superAdminCount <= 1) {
                throw new RuntimeException("Cannot delete the last SUPER_ADMIN");
            }
        }

        adminRepository.delete(entity);
        logger.info("Admin deleted successfully: {}", adminId);
    }

    @Override
    @Transactional
    public AdminResponseDto changeStatus(String adminId, Boolean isActive) {
        logger.info("Changing admin status: ID={}, isActive={}", adminId, isActive);

        AdminEntity entity = adminRepository.findByAdminId(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + adminId));

        // Prevent deactivating the last SUPER_ADMIN
        if (!isActive && "SUPER_ADMIN".equals(entity.getAdminRole())) {
            long superAdminCount = adminRepository.countByAdminRole("SUPER_ADMIN");
            if (superAdminCount <= 1) {
                throw new RuntimeException("Cannot deactivate the last SUPER_ADMIN");
            }
        }

        entity.setAdminIsActive(isActive);
        AdminEntity saved = adminRepository.save(entity);

        logger.info("Admin status changed: {} -> {}", adminId, isActive);
        return mapToResponseDto(saved);
    }

    @Override
    @Transactional
    public AdminResponseDto lockAdmin(String adminId, Boolean isLocked) {
        logger.info("Locking/unlocking admin: ID={}, isLocked={}", adminId, isLocked);

        AdminEntity entity = adminRepository.findByAdminId(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + adminId));

        // Prevent locking the last SUPER_ADMIN
        if (isLocked && "SUPER_ADMIN".equals(entity.getAdminRole())) {
            long superAdminCount = adminRepository.countByAdminRole("SUPER_ADMIN");
            if (superAdminCount <= 1) {
                throw new RuntimeException("Cannot lock the last SUPER_ADMIN");
            }
        }

        entity.setAdminIsLocked(isLocked);
        AdminEntity saved = adminRepository.save(entity);

        logger.info("Admin lock status changed: {} -> {}", adminId, isLocked);
        return mapToResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public long getActiveAdminCount() {
        return adminRepository.countByAdminIsActive(true);
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalAdminCount() {
        return adminRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long getSuperAdminCount() {
        return adminRepository.countByAdminRole("SUPER_ADMIN");
    }

    // ===== MAPPER =====
    private AdminResponseDto mapToResponseDto(AdminEntity entity) {
        return AdminResponseDto.builder()
                .adminId(entity.getAdminId())
                .adminFirstName(entity.getAdminFirstName())
                .adminLastName(entity.getAdminLastName())
                .adminMobileNumber(entity.getAdminMobileNumber())
                .adminAddress(entity.getAdminAddress())
                .adminEmail(entity.getAdminEmail())
                .adminRole(entity.getAdminRole())
                .adminDepartment(entity.getAdminDepartment())
                .adminIsActive(entity.getAdminIsActive())
                .adminIsLocked(entity.getAdminIsLocked())
                .build();
    }
}