package com.cctv.security;

import com.cctv.entity.StaffEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Wraps StaffEntity into Spring Security's UserDetails — mirrors AdminDetails exactly.
 * Used by EmployeeUserDetailsService and EmployeeAuthController.
 */
public class StaffDetails implements UserDetails {

    private static final Logger logger = LoggerFactory.getLogger(StaffDetails.class);

    private static final String DEFAULT_ROLE = "EMPLOYEE";

    private final StaffEntity empId;

    public StaffDetails(StaffEntity empId) {
        if (empId == null) {
            throw new IllegalArgumentException("StaffEntity cannot be null");
        }
        this.empId = empId;
    }

    /**
     * Role authority — prefixed with "ROLE_" so hasRole("EMPLOYEE") works in @PreAuthorize.
     * Falls back to ROLE_EMPLOYEE if the status field is absent/null.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Employees have a fixed role; extend here if you add role columns later.
        String authority = "ROLE_" + DEFAULT_ROLE;
        logger.trace("EmployeeDetails authorities: [{}] for employeeId: {}", authority, empId.getEmpId());
        return List.of(new SimpleGrantedAuthority(authority));
    }

    /**
     * Password used for authentication — stored (BCrypt-hashed) in StaffEntity.password.
     */
    @Override
    public String getPassword() {
        return empId.getPassword();
    }

    /**
     * Username = employeeId (e.g. "EMP001") — unique, used as JWT subject.
     */
    @Override
    public String getUsername() {
        return empId.getEmpId();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // Mirror AdminDetails pattern: extend with a lock field on StaffEntity if needed.
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Disabled employees cannot log in.
     * Reads from StaffEntity.status — treat "ACTIVE" as enabled, anything else as disabled.
     */
    @Override
    public boolean isEnabled() {
        String status = empId.getStatus();
        if (status == null) {
            logger.warn("Employee {} has null status — treating as enabled", empId.getEmpId());
            return true;
        }
        boolean active = "ACTIVE".equalsIgnoreCase(status.trim());
        if (!active) {
            logger.warn("Employee {} is disabled (status={})", empId.getEmpId(), status);
        }
        return active;
    }

    // ── Convenience getters ──────────────────────────────────────────────────

    public StaffEntity getStaffEntity() {
        return empId;
    }

    public Long getEmployeePrimeId() {
        return empId.getEmployeePrimeId();
    }

    public String getEmpId() {
        return empId.getEmpId();
    }

    public String getFirstName() {
        return empId.getFirstName();
    }

    public String getLastName(){
        return empId.getLastName();
    }

    public String getRole() {
        return empId.getRole();
    }

}