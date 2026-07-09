package com.cctv.repository;

import com.cctv.entity.InspectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InspectionRepository extends JpaRepository<InspectionEntity, Long> {

    List<InspectionEntity> findByDepartment_IdOrderByVisitDateDesc(Long departmentId);

    Optional<InspectionEntity> findFirstByDepartment_IdOrderByVisitDateDescCreatedAtDesc(Long departmentId);

    boolean existsByDepartment_IdAndVisitDate(Long departmentId, LocalDate visitDate);
}