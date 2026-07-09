package com.cctv.controller;

import com.cctv.dto.request.AdminRequestDto;
import com.cctv.dto.response.AdminResponseDto;
import com.cctv.entity.AdminEntity;
import com.cctv.repository.AdminRepository;
import com.cctv.service.AdminService;
import com.cctv.utils.AdminIdGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    private final AdminService adminService;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final AdminIdGenerator adminIdGenerator;

    public AdminController(AdminService adminService,
                           AdminRepository adminRepository,
                           PasswordEncoder passwordEncoder,
                           AdminIdGenerator adminIdGenerator) {
        this.adminService = adminService;
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminIdGenerator = adminIdGenerator;
    }

    // ============================================================
    // 1. BOOTSTRAP - Create First SUPER_ADMIN (ONLY ONCE)
    // ============================================================
    @PostMapping("/bootstrap")
    public ResponseEntity<?> bootstrap(@RequestBody Map<String, String> request) {
        logger.info("=========================================");
        logger.info("BOOTSTRAP ENDPOINT CALLED");
        logger.info("=========================================");

        boolean superAdminExists = adminRepository.existsByAdminRole("SUPER_ADMIN");

        if (superAdminExists) {
            logger.warn("Bootstrap blocked - SUPER_ADMIN already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "error", "Bootstrap already completed. This endpoint is now disabled.",
                    "message", "Use /api/admin/auth/login to login"
            ));
        }

        String mobile = request.get("mobile");
        String password = request.get("password");
        String firstName = request.getOrDefault("firstName", "Super");
        String lastName = request.getOrDefault("lastName", "Admin");
        String email = request.getOrDefault("email", "superadmin@cctv.com");

        if (mobile == null || mobile.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "mobile is required"));
        }

        if (password == null || password.length() < 6) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "password must be at least 6 characters"
            ));
        }

        if (adminRepository.findByAdminMobileNumber(mobile).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Mobile number already registered"
            ));
        }

        String uniqueAdminId = adminIdGenerator.generateUniqueAdminId();

        AdminEntity superAdmin = AdminEntity.builder()
                .adminId(uniqueAdminId)
                .adminFirstName(firstName)
                .adminLastName(lastName)
                .adminMobileNumber(mobile)
                .adminEmail(email)
                .adminPassword(passwordEncoder.encode(password))
                .adminRole("SUPER_ADMIN")
                .adminDepartment("Management")
                .adminIsActive(true)
                .adminIsLocked(false)
                .build();

        AdminEntity saved = adminRepository.save(superAdmin);

        logger.info("=========================================");
        logger.info("SUPER_ADMIN CREATED SUCCESSFULLY");
        logger.info("Admin ID: {}", saved.getAdminId());
        logger.info("Mobile: {}", mobile);
        logger.info("Role: SUPER_ADMIN");
        logger.info("=========================================");

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "SUPER_ADMIN created successfully. This endpoint is now permanently disabled.",
                "adminId", saved.getAdminId(),
                "mobile", mobile,
                "email", email,
                "role", "SUPER_ADMIN",
                "firstName", firstName,
                "lastName", lastName
        ));
    }

    // ============================================================
    // 2. CREATE ADMIN (SUPER_ADMIN only)
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PostMapping("/create-admin")
    public ResponseEntity<?> createAdmin(@RequestBody AdminRequestDto requestDto) {
        logger.info("POST /api/admin/create-admin - Creating new admin: {}",
                requestDto.getAdminFirstName());

        try {
            AdminResponseDto created = adminService.createAdmin(requestDto);
            logger.info("Admin created successfully with ID: {}", created.getAdminId());
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            logger.error("Error creating admin", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to create admin: " + e.getMessage()));
        }
    }

    // ============================================================
    // 3. GET ALL ADMINS
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/get-all-admin")
    public ResponseEntity<?> getAllAdmins() {
        logger.info("GET /api/admin/get-all-admin - Fetching all admins");

        try {
            List<AdminResponseDto> admins = adminService.getAllAdmins();
            if (admins.isEmpty()) {
                return ResponseEntity.ok(Map.of("message", "No admins found."));
            }
            return ResponseEntity.ok(admins);
        } catch (Exception e) {
            logger.error("Error fetching all admins", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to retrieve admins list"));
        }
    }

    // ============================================================
    // 4. GET ADMIN BY ADMIN ID
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/get-admin-by-adminId/{adminId}")
    public ResponseEntity<?> getAdminByAdminId(@PathVariable String adminId) {
        logger.info("GET /api/admin/get-admin-by-adminId/{}", adminId);

        try {
            AdminResponseDto admin = adminService.getAdminByAdminId(adminId);
            return ResponseEntity.ok(admin);
        } catch (RuntimeException e) {
            logger.warn("Admin not found: {}", adminId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Admin not found with ID: " + adminId));
        } catch (Exception e) {
            logger.error("Error fetching admin", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error retrieving admin details"));
        }
    }

    // ============================================================
    // 5. GET ADMIN BY MOBILE
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/get-admin-by-mobile/{mobile}")
    public ResponseEntity<?> getAdminByMobile(@PathVariable String mobile) {
        logger.info("GET /api/admin/get-admin-by-mobile/{}", mobile);

        try {
            AdminResponseDto admin = adminService.getAdminByMobile(mobile);
            return ResponseEntity.ok(admin);
        } catch (RuntimeException e) {
            logger.warn("Admin not found with mobile: {}", mobile);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Admin not found with mobile: " + mobile));
        } catch (Exception e) {
            logger.error("Error fetching admin by mobile", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error retrieving admin details"));
        }
    }

    // ============================================================
    // 6. UPDATE ADMIN (Full Update)
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PutMapping("/update-admin-by-adminId/{adminId}")
    public ResponseEntity<?> updateAdmin(
            @PathVariable String adminId,
            @RequestBody AdminRequestDto requestDto) {

        logger.info("PUT /api/admin/update-admin-by-adminId/{}", adminId);

        try {
            AdminResponseDto updated = adminService.updateAdmin(adminId, requestDto);
            logger.info("Admin updated successfully: {}", adminId);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            logger.warn("Update failed - admin not found: {}", adminId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Admin not found with ID: " + adminId));
        } catch (Exception e) {
            logger.error("Error updating admin", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to update admin: " + e.getMessage()));
        }
    }

    // ============================================================
    // 7. PATCH ADMIN (Partial Update)
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PatchMapping("/patch-admin-by-adminId/{adminId}")
    public ResponseEntity<?> patchAdmin(
            @PathVariable String adminId,
            @RequestBody AdminRequestDto requestDto) {

        logger.info("PATCH /api/admin/patch-admin-by-adminId/{}", adminId);

        try {
            AdminResponseDto updated = adminService.patchAdmin(adminId, requestDto);
            logger.info("Admin patched successfully: {}", adminId);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            logger.warn("Patch failed - admin not found: {}", adminId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Admin not found with ID: " + adminId));
        } catch (Exception e) {
            logger.error("Error patching admin", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to patch admin: " + e.getMessage()));
        }
    }

    // ============================================================
    // 8. DELETE ADMIN
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @DeleteMapping("/delete-admin-by-adminId/{adminId}")
    public ResponseEntity<?> deleteAdmin(@PathVariable String adminId) {
        logger.info("DELETE /api/admin/delete-admin-by-adminId/{}", adminId);

        try {
            adminService.deleteAdmin(adminId);
            logger.info("Admin deleted successfully: {}", adminId);
            return ResponseEntity.ok(Map.of(
                    "message", "Admin deleted successfully: " + adminId
            ));
        } catch (RuntimeException e) {
            logger.warn("Delete failed - admin not found: {}", adminId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Admin not found with ID: " + adminId));
        } catch (Exception e) {
            logger.error("Error deleting admin", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to delete admin: " + e.getMessage()));
        }
    }

    // ============================================================
    // 9. CHANGE ADMIN STATUS (Active/Inactive)
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PatchMapping("/change-status/{adminId}")
    public ResponseEntity<?> changeStatus(
            @PathVariable String adminId,
            @RequestParam Boolean isActive) {

        logger.info("PATCH /api/admin/change-status/{} - isActive: {}", adminId, isActive);

        try {
            AdminResponseDto updated = adminService.changeStatus(adminId, isActive);
            logger.info("Admin status changed: {} -> {}", adminId, isActive);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            logger.warn("Admin not found: {}", adminId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Admin not found with ID: " + adminId));
        } catch (Exception e) {
            logger.error("Error changing admin status", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to change admin status: " + e.getMessage()));
        }
    }

    // ============================================================
    // 10. LOCK/UNLOCK ADMIN
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PatchMapping("/lock-admin/{adminId}")
    public ResponseEntity<?> lockAdmin(
            @PathVariable String adminId,
            @RequestParam Boolean isLocked) {

        logger.info("PATCH /api/admin/lock-admin/{} - isLocked: {}", adminId, isLocked);

        try {
            AdminResponseDto updated = adminService.lockAdmin(adminId, isLocked);
            logger.info("Admin lock status changed: {} -> {}", adminId, isLocked);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            logger.warn("Admin not found: {}", adminId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Admin not found with ID: " + adminId));
        } catch (Exception e) {
            logger.error("Error locking/unlocking admin", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to lock/unlock admin: " + e.getMessage()));
        }
    }

    // ============================================================
    // 11. GET ADMIN STATS
    // ============================================================
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        logger.info("GET /api/admin/stats");

        try {
            long total = adminService.getTotalAdminCount();
            long active = adminService.getActiveAdminCount();
            long superAdmin = adminService.getSuperAdminCount();
            long regularAdmin = total - superAdmin;

            return ResponseEntity.ok(Map.of(
                    "totalAdmins", total,
                    "activeAdmins", active,
                    "inactiveAdmins", total - active,
                    "superAdmins", superAdmin,
                    "regularAdmins", regularAdmin
            ));
        } catch (Exception e) {
            logger.error("Error getting admin stats", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to get admin stats: " + e.getMessage()));
        }
    }

    // ============================================================
    // 12. RESET ADMIN (Temporary - For Testing Only)
    // ============================================================
    @PostMapping("/reset-admin")
    public ResponseEntity<?> resetAdmin(@RequestBody Map<String, String> request) {
        logger.info("=========================================");
        logger.info("RESET ADMIN ENDPOINT CALLED");
        logger.info("=========================================");

        String mobile = request.get("mobile");
        String password = request.get("password");
        String firstName = request.getOrDefault("firstName", "Super");
        String lastName = request.getOrDefault("lastName", "Admin");
        String email = request.getOrDefault("email", "superadmin@cctv.com");

        if (mobile == null || mobile.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "mobile is required"));
        }

        if (password == null || password.length() < 6) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "password must be at least 6 characters"
            ));
        }

        adminRepository.findByAdminMobileNumber(mobile)
                .ifPresent(admin -> {
                    adminRepository.delete(admin);
                    logger.info("Deleted existing admin with mobile: {}", mobile);
                });

        String uniqueAdminId = adminIdGenerator.generateUniqueAdminId();

        AdminEntity superAdmin = AdminEntity.builder()
                .adminId(uniqueAdminId)
                .adminFirstName(firstName)
                .adminLastName(lastName)
                .adminMobileNumber(mobile)
                .adminEmail(email)
                .adminPassword(passwordEncoder.encode(password))
                .adminRole("SUPER_ADMIN")
                .adminDepartment("Management")
                .adminIsActive(true)
                .adminIsLocked(false)
                .build();

        AdminEntity saved = adminRepository.save(superAdmin);

        logger.info("=========================================");
        logger.info("ADMIN RESET SUCCESSFUL");
        logger.info("New Admin ID: {}", saved.getAdminId());
        logger.info("Mobile: {}", mobile);
        logger.info("=========================================");

        return ResponseEntity.ok(Map.of(
                "message", "Admin reset successfully!",
                "adminId", saved.getAdminId(),
                "mobile", mobile,
                "password", password,
                "role", "SUPER_ADMIN",
                "firstName", firstName,
                "lastName", lastName
        ));
    }
}