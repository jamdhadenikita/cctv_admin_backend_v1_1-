package com.cctv.repository;

import com.cctv.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
    List<DepartmentEntity> findByCompany_CompanyId(Long companyId);
}