package com.cctv.repository;

import com.cctv.entity.CameraDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CameraDetailRepository extends JpaRepository<CameraDetailEntity, Long> {
    List<CameraDetailEntity> findByDepartment_IdAndStatus(Long departmentId, String status);
    List<CameraDetailEntity> findByCompany_CompanyId(Long companyId);
    long countByDepartment_IdAndStatus(Long departmentId, String status);
}