package com.cctv.repository;

import com.cctv.entity.StaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StaffRepository extends JpaRepository<StaffEntity, Long> {

    Optional<StaffEntity> findByEmpId(String empId);

    Optional<StaffEntity> findByEmail(String email);

    Optional<StaffEntity> findByMobile(String mobile);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

    boolean existsByEmpId(String empId);

    @Query("SELECT s FROM StaffEntity s WHERE " +
            "(:search IS NULL OR :search = '' OR " +
            "LOWER(s.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(s.lastName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(s.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "s.mobile LIKE CONCAT('%', :search, '%')) AND " +
            "(:role IS NULL OR :role = '' OR s.role = :role) AND " +
            "(:status IS NULL OR :status = '' OR s.status = :status)")
    List<StaffEntity> searchStaff(@Param("search") String search,
                                  @Param("role") String role,
                                  @Param("status") String status);

    long countByStatus(String status);

    long countByRole(String role);
}