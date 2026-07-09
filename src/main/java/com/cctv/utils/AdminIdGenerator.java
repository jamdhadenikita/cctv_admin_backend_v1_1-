package com.cctv.utils;

import com.cctv.repository.AdminRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class AdminIdGenerator {

    private static final Logger logger = LoggerFactory.getLogger(AdminIdGenerator.class);

    private static final String PREFIX = "ADM";
    private static final int MAX_ATTEMPTS = 10;

    private final AdminRepository adminRepository;
    private final SecureRandom random = new SecureRandom();

    public AdminIdGenerator(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public String generateUniqueAdminId() {
        int attempts = 0;

        while (attempts < MAX_ATTEMPTS) {
            String candidate = generateCandidate();
            if (!adminRepository.existsByAdminId(candidate)) {
                logger.info("Generated unique adminId: {} after {} attempts", candidate, attempts + 1);
                return candidate;
            }
            attempts++;
            logger.debug("Attempt {}: adminId {} already exists, retrying...", attempts, candidate);
        }

        throw new RuntimeException("Failed to generate unique adminId after " + MAX_ATTEMPTS + " attempts.");
    }

    private String generateCandidate() {
        int number = random.nextInt(10000);
        return PREFIX + String.format("%04d", number);
    }
}