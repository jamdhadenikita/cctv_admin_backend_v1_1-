package com.cctv.controller;


import com.cctv.dto.request.CompanyRequestDto;
import com.cctv.dto.request.CompanyStatsDto;
import com.cctv.dto.request.DepartmentDto;
import com.cctv.dto.response.CompanyResponseDto;
import com.cctv.service.CompanyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private static final Logger log = LoggerFactory.getLogger(CompanyController.class);

    private final CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    // ──────────────────────────────────────────────────────────
    //          LIST / FILTER — Company Management table
    // ──────────────────────────────────────────────────────────

    /** GET /api/companies?search=&amcStatus=&warrantyStatus= — list + filter, mirrors the table + filter bar */
    @GetMapping
    public ResponseEntity<List<CompanyResponseDto>> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String amcStatus,
            @RequestParam(required = false) String warrantyStatus) {

        log.info("GET /api/companies | search='{}', amcStatus='{}', warrantyStatus='{}'",
                search, amcStatus, warrantyStatus);

        List<CompanyResponseDto> companies = service.findAll(search, amcStatus, warrantyStatus);
        log.info("Returning {} companies", companies.size());
        return ResponseEntity.ok(companies);
    }

    // ──────────────────────────────────────────────────────────
    //          GET BY ID — "View Details" modal
    // ──────────────────────────────────────────────────────────

    /** GET /api/companies/{id} — used by the "View Details" modal */
    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponseDto> getById(@PathVariable Long id) {
        log.info("GET /api/companies/{}", id);
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * GET /api/companies/{id}/departments — used by Monthly Inspection's
     * "Select Company" step to populate the Department dropdown
     * (returns just id, dept_name, pic_id — no camera/AMC/warranty data).
     */
    @GetMapping("/{id}/departments")
    public ResponseEntity<List<DepartmentDto>> getDepartments(@PathVariable Long id) {
        log.info("GET /api/companies/{}/departments", id);
        List<DepartmentDto> departments = service.getDepartmentsByCompanyId(id);
        log.info("companyId {} → {} departments returned", id, departments.size());
        return ResponseEntity.ok(departments);
    }

    // ──────────────────────────────────────────────────────────
    //          STATS — dashboard stat cards
    // ──────────────────────────────────────────────────────────

    /** GET /api/companies/stats — powers the 5 stat cards on the dashboard */
    @GetMapping("/stats")
    public ResponseEntity<CompanyStatsDto> getStats() {
        log.info("GET /api/companies/stats");
        return ResponseEntity.ok(service.getStats());
    }

    // ──────────────────────────────────────────────────────────
    //          CREATE — "Add Company"
    // ──────────────────────────────────────────────────────────

    /** POST /api/companies — "Add Company" */
    @PostMapping
    public ResponseEntity<CompanyResponseDto> create(@RequestBody CompanyRequestDto request) {
        log.info("POST /api/companies | name='{}'", request.getCompanyName());
        CompanyResponseDto created = service.create(request);
        log.info("Company created → companyId: {}", created.getCompanyId());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ──────────────────────────────────────────────────────────
    //          UPDATE — "Edit Company" (full + partial)
    // ──────────────────────────────────────────────────────────

    /** PUT /api/companies/{id} — full replace, used by "Edit Company" save */
    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponseDto> update(@PathVariable Long id,
                                                     @RequestBody CompanyRequestDto request) {
        log.info("PUT /api/companies/{}", id);
        return ResponseEntity.ok(service.update(id, request));
    }

    /** PATCH /api/companies/{id} — partial update (e.g. quick status/notes edit) */
    @PatchMapping("/{id}")
    public ResponseEntity<CompanyResponseDto> patch(@PathVariable Long id,
                                                    @RequestBody CompanyRequestDto request) {
        log.info("PATCH /api/companies/{}", id);
        return ResponseEntity.ok(service.patch(id, request));
    }

    // ──────────────────────────────────────────────────────────
    //          DELETE — "Delete Permanently"
    // ──────────────────────────────────────────────────────────

    /** DELETE /api/companies/{id} — "Delete Permanently" */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("DELETE /api/companies/{}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}