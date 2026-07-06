package com.cctv.service;

import com.cctv.dto.request.StaffRequestDto;

import com.cctv.dto.request.StaffStatsDto;
import com.cctv.dto.response.StaffResponseDto;

import java.util.List;

public interface StaffService {

    StaffResponseDto create(StaffRequestDto request);

    StaffResponseDto update(Long id, StaffRequestDto request);

    StaffResponseDto patch(Long id, StaffRequestDto request);

    void delete(Long id);

    StaffResponseDto findById(Long id);

    List<StaffResponseDto> findAll(String search, String role, String status);

    StaffStatsDto getStats();

    StaffResponseDto findByEmpId(String empId);

    StaffResponseDto findByEmail(String email);
}