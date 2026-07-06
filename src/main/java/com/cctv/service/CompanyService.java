package com.cctv.service;

import com.cctv.dto.request.CompanyRequestDto;
import com.cctv.dto.request.CompanyStatsDto;
import com.cctv.dto.request.DepartmentDto;
import com.cctv.dto.response.CompanyResponseDto;

import java.util.List;

public interface CompanyService {

    CompanyResponseDto create(CompanyRequestDto request);

    List<CompanyResponseDto> findAll(String search, String amcStatus, String warrantyStatus);

    CompanyResponseDto findById(Long id);

    CompanyStatsDto getStats();

    CompanyResponseDto update(Long id, CompanyRequestDto request);

    CompanyResponseDto patch(Long id, CompanyRequestDto request);

    void delete(Long id);

    List<DepartmentDto> getDepartmentsByCompanyId(Long companyId);
}