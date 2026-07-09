package com.cctv.security;


import com.cctv.entity.AdminEntity;
import com.cctv.repository.AdminRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class AdminUserDetailsService implements UserDetailsService {

    private final AdminRepository adminRepository;

    public AdminUserDetailsService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // username = adminMobileNumber (or adminId if you changed it)
        AdminEntity admin = adminRepository.findByAdminMobileNumber(username)
                .orElseThrow(() -> new UsernameNotFoundException("Admin not found with mobile: " + username));
        return new AdminDetails(admin);
    }
}