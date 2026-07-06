package com.cctv.controller;

import com.cctv.dto.request.StaffRequestDto;
import com.cctv.dto.request.StaffStatsDto;
import com.cctv.dto.response.StaffResponseDto;
import com.cctv.service.StaffService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    private static final Logger log = LoggerFactory.getLogger(StaffController.class);

    private final StaffService service;

    public StaffController(StaffService service) {
        this.service = service;
    }

    // ===== CREATE STAFF =====
    @PostMapping
    public ResponseEntity<StaffResponseDto> create(@RequestBody StaffRequestDto request) {
        log.info("POST /api/staff - Creating new staff member");
        StaffResponseDto created = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ===== GET ALL STAFF (with filters) =====
    @GetMapping
    public ResponseEntity<List<StaffResponseDto>> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String status) {
        log.info("GET /api/staff - search: {}, role: {}, status: {}", search, role, status);
        List<StaffResponseDto> staff = service.findAll(search, role, status);
        return ResponseEntity.ok(staff);
    }

    // ===== GET STAFF BY ID =====
    @GetMapping("/{id}")
    public ResponseEntity<StaffResponseDto> getById(@PathVariable Long id) {
        log.info("GET /api/staff/{}", id);
        return ResponseEntity.ok(service.findById(id));
    }

    // ===== GET STAFF BY EMPLOYEE ID =====
    @GetMapping("/emp/{empId}")
    public ResponseEntity<StaffResponseDto> getByEmpId(@PathVariable String empId) {
        log.info("GET /api/staff/emp/{}", empId);
        return ResponseEntity.ok(service.findByEmpId(empId));
    }

    // ===== GET STAFF BY EMAIL =====
    @GetMapping("/email/{email}")
    public ResponseEntity<StaffResponseDto> getByEmail(@PathVariable String email) {
        log.info("GET /api/staff/email/{}", email);
        return ResponseEntity.ok(service.findByEmail(email));
    }

    // ===== GET STATS =====
    @GetMapping("/stats")
    public ResponseEntity<StaffStatsDto> getStats() {
        log.info("GET /api/staff/stats");
        return ResponseEntity.ok(service.getStats());
    }

    // ===== UPDATE STAFF (Full) =====
    @PutMapping("/{id}")
    public ResponseEntity<StaffResponseDto> update(@PathVariable Long id,
                                                   @RequestBody StaffRequestDto request) {
        log.info("PUT /api/staff/{}", id);
        return ResponseEntity.ok(service.update(id, request));
    }

    // ===== PATCH STAFF (Partial) =====
    @PatchMapping("/{id}")
    public ResponseEntity<StaffResponseDto> patch(@PathVariable Long id,
                                                  @RequestBody StaffRequestDto request) {
        log.info("PATCH /api/staff/{}", id);
        return ResponseEntity.ok(service.patch(id, request));
    }

    // ===== DELETE STAFF =====
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("DELETE /api/staff/{}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}