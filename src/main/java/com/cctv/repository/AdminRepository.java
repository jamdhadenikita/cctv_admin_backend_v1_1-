package com.cctv.repository;

import com.cctv.entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<AdminEntity, Long> {

    // ===== FIND BY UNIQUE FIELDS =====
    Optional<AdminEntity> findByAdminId(String adminId);

    Optional<AdminEntity> findByAdminMobileNumber(String adminMobileNumber);

    Optional<AdminEntity> findByAdminEmail(String adminEmail);

    // ===== EXISTS BY UNIQUE FIELDS =====
    boolean existsByAdminId(String adminId);

    boolean existsByAdminMobileNumber(String adminMobileNumber);

    boolean existsByAdminEmail(String adminEmail);

    boolean existsByAdminRole(String adminRole);

    // ===== COUNT BY ROLE =====
    long countByAdminRole(String adminRole);

    long countByAdminIsActive(boolean isActive);

    // ===== SEARCH ADMINS WITH FILTERS =====
    @Query("SELECT a FROM AdminEntity a WHERE " +
            "(:search IS NULL OR :search = '' OR " +
            "LOWER(a.adminFirstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(a.adminLastName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(a.adminEmail) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "a.adminMobileNumber LIKE CONCAT('%', :search, '%')) AND " +
            "(:role IS NULL OR :role = '' OR a.adminRole = :role) AND " +
            "(:isActive IS NULL OR a.adminIsActive = :isActive)")
    List<AdminEntity> searchAdmins(@Param("search") String search,
                                   @Param("role") String role,
                                   @Param("isActive") Boolean isActive);

    // ===== FIND BY ROLE =====
    List<AdminEntity> findByAdminRole(String adminRole);

    List<AdminEntity> findByAdminIsActive(boolean isActive);

    // ===== FIND BY DEPARTMENT =====
    List<AdminEntity> findByAdminDepartment(String adminDepartment);

    // ===== GET LATEST ADMIN ID FOR GENERATION =====
    @Query("SELECT a.adminId FROM AdminEntity a ORDER BY a.id DESC LIMIT 1")
    Optional<String> findLatestAdminId();

    // ===== CHECK IF SUPER_ADMIN EXISTS =====
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM AdminEntity a WHERE a.adminRole = 'SUPER_ADMIN'")
    boolean hasSuperAdmin();

    // ===== GET ALL ACTIVE ADMINS =====
    List<AdminEntity> findAllByAdminIsActiveTrue();

    // ===== GET ALL INACTIVE ADMINS =====
    List<AdminEntity> findAllByAdminIsActiveFalse();
}