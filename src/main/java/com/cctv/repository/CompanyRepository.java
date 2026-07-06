package com.cctv.repository;

import com.cctv.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CompanyRepository extends JpaRepository<CompanyEntity, Long> {

    @Query("""
           SELECT DISTINCT c FROM CompanyEntity c
           WHERE (:q IS NULL OR :q = '' OR
                  LOWER(c.companyName) LIKE LOWER(CONCAT('%', :q, '%')) OR
                  LOWER(c.contactPerson) LIKE LOWER(CONCAT('%', :q, '%')) OR
                  LOWER(c.mobileNumber) LIKE LOWER(CONCAT('%', :q, '%')))
           """)
    List<CompanyEntity> search(@Param("q") String q);
}