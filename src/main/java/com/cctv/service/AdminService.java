package com.cctv.service;

import com.cctv.dto.request.AdminRequestDto;
import com.cctv.dto.response.AdminResponseDto;

import java.util.List;

public interface AdminService {

    // Create
    AdminResponseDto createAdmin(AdminRequestDto requestDto);

    // Read
    AdminResponseDto getAdminByAdminId(String adminId);

    AdminResponseDto getAdminByMobile(String mobile);

    AdminResponseDto getAdminByEmail(String email);

    List<AdminResponseDto> getAllAdmins();

    List<AdminResponseDto> searchAdmins(String search, String role, Boolean isActive);

    // Update
    AdminResponseDto updateAdmin(String adminId, AdminRequestDto requestDto);

    AdminResponseDto patchAdmin(String adminId, AdminRequestDto requestDto);

    // Delete
    void deleteAdmin(String adminId);

    // Status Management
    AdminResponseDto changeStatus(String adminId, Boolean isActive);

    AdminResponseDto lockAdmin(String adminId, Boolean isLocked);

    // Stats
    long getActiveAdminCount();

    long getTotalAdminCount();

    long getSuperAdminCount();
}