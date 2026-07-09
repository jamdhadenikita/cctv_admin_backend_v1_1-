package com.cctv.repository;

import com.cctv.entity.InspectionCameraEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InspectionCameraRepository extends JpaRepository<InspectionCameraEntity, Long> {
}