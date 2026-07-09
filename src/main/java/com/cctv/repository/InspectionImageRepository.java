package com.cctv.repository;

import com.cctv.entity.InspectionImageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InspectionImageRepository extends JpaRepository<InspectionImageEntity, Long> {
}