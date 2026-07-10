package com.cctv.security;

import com.cctv.entity.StaffEntity;
import com.cctv.repository.StaffRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Loads StaffEntity by employeeId (e.g. "EMP001") for Spring Security.
 * Mirrors AdminUserDetailsService exactly — used only by EmployeeAuthController's
 * dedicated AuthenticationManager bean.
 */
@Service
public class StaffUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(StaffUserDetailsService.class);

    private final StaffRepository staffRepository;

    public StaffUserDetailsService(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }

    /**
     * username here = employeeId (e.g. "EMP001"), which is the JWT subject.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.debug("Loading staff by empId or mobile: {}", username);

        StaffEntity staff = staffRepository.findByEmpId(username)
                .or(() -> staffRepository.findByMobile(username))
                .orElseThrow(() -> {
                    logger.warn("Staff not found with empId or mobile: {}", username);
                    return new UsernameNotFoundException("Staff not found: " + username);
                });

        logger.debug("Staff loaded: {} (status={})", username, staff.getStatus());
        return new StaffDetails(staff);
    }
}