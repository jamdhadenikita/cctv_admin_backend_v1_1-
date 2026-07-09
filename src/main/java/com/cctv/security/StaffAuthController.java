package com.cctv.security;

import com.cctv.entity.StaffEntity;
import com.cctv.repository.StaffRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;

import com.cctv.entity.StaffEntity;        // ? ADD THIS IMPORT
import com.cctv.repository.StaffRepository; // ? ADD THIS IMPORT
import com.cctv.config.BcryptEncoderConfig;

/**
 * Staff authentication controller â€” mirrors AuthController exactly.
 *
 * Endpoints:
 *   POST /api/Staff/auth/login    â†’ sets staff_token + staff_refresh_token cookies
 *   POST /api/Staff/auth/refresh  â†’ rotates staff_token cookie
 *   POST /api/Staff/auth/logout   â†’ clears both cookies
 *
 * Uses a SEPARATE AuthenticationManager bean (employeeAuthenticationManager) so that
 * admin and Staff authentication pipelines are completely isolated.
 */
@RestController
@RequestMapping("/api/staff/auth")
public class StaffAuthController {

    private static final Logger logger = LoggerFactory.getLogger(StaffAuthController.class);

    private static final String ACCESS_COOKIE  = "staff_token";
    private static final String REFRESH_COOKIE = "staff_refresh_token";

    private final AuthenticationManager staffAuthenticationManager;
    private final JwtUtil jwtUtil;
    private final StaffUserDetailsService staffUserDetailsService;

    @Value("${jwt.expiration}")
    private Long accessTokenExpiration;

    @Value("${jwt.refresh-expiration}")
    private Long refreshTokenExpiration;

    @Value("${app.cookie.secure:false}")
    private boolean cookieSecure;

    private final StaffRepository staffRepository;  // ? ADD THIS
    private final BcryptEncoderConfig passwordEncoder;    // ? ADD THIS

    public StaffAuthController(
            @Qualifier("staffAuthenticationManager") AuthenticationManager staffAuthenticationManager,
            JwtUtil jwtUtil,
            StaffUserDetailsService staffUserDetailsService,
            StaffRepository staffRepository,        // ? ADD THIS
            BcryptEncoderConfig passwordEncoder) {        // ? ADD THIS

        this.staffAuthenticationManager = staffAuthenticationManager;
        this.jwtUtil = jwtUtil;
        this.staffUserDetailsService = staffUserDetailsService;
        this.staffRepository = staffRepository;    // ? ADD THIS
        this.passwordEncoder = passwordEncoder;          // ? ADD THIS

        logger.info("StaffAuthController initialized");
    }


    // â”€â”€ Cookie helpers (identical policy to AuthController) â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€

    private ResponseCookie buildCookie(String name, String value, String path, long maxAgeMs) {
        return ResponseCookie.from(name, value)
                .httpOnly(true)
                .secure(false)          // flip to cookieSecure for prod
                .sameSite("Lax")
                .path(path)
                .maxAge(Duration.ofMillis(maxAgeMs))
                .build();
    }

    private ResponseCookie clearCookie(String name, String path) {
        return ResponseCookie.from(name, "")
                .httpOnly(true)
                .secure(false)
                .sameSite("Lax")
                .path(path)
                .maxAge(0)
                .build();
    }

    // â”€â”€ POST /api/Staff/auth/login â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request,
                                   HttpServletResponse response) {

        String staffMobile = request.get("mobile");
        String password   = request.get("password");

        logger.info("Staff login attempt for staffMobile: {}", staffMobile);

        // --  DEBUG BLOCK --
        try {
            StaffEntity staff = staffRepository.findByMobile(staffMobile).orElse(null);
            if (staff != null) {
                boolean matches = passwordEncoder.matches(password, staff.getPassword());
                logger.info("DEBUG - Password match result: {}", matches);
                logger.info("DEBUG - Stored hash: {}", staff.getPassword());
                logger.info("DEBUG - Input password: {}", password);
            } else {
                logger.info("DEBUG - Staff not found: {}", staffMobile);
            }
        } catch (Exception e) {
            logger.error("DEBUG - Error checking password", e);
        }

       //---- end debug----//

        if (staffMobile == null || staffMobile.trim().isEmpty()) {
            logger.warn("Staff login attempt with missing staffMobile");
            return ResponseEntity.badRequest().body(Map.of("error", "staffMobile is required"));
        }

        try {
            // Authenticates against StaffUserDetailsService via employeeAuthenticationManager
            staffAuthenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(staffMobile.trim(), password)
            );

            final UserDetails userDetails = staffUserDetailsService.loadUserByUsername(staffMobile.trim());
            final String accessToken  = jwtUtil.generateToken(userDetails);
            final String refreshToken = jwtUtil.generateRefreshToken(userDetails);

            response.addHeader(HttpHeaders.SET_COOKIE,
                    buildCookie(ACCESS_COOKIE,  accessToken,  "/", accessTokenExpiration).toString());
            response.addHeader(HttpHeaders.SET_COOKIE,
                    buildCookie(REFRESH_COOKIE, refreshToken, "/", refreshTokenExpiration).toString());

            // Cast to StaffDetails to pull extra fields
            StaffDetails emp = (StaffDetails) userDetails;

            logger.info("Staff login successful for staffMobile: {}", staffMobile);

            return ResponseEntity.ok(Map.of(
                    "message",         "Login successful",
                    "empId",      emp.getEmpId(),
                    "employeePrimeId", emp.getEmployeePrimeId() != null ? emp.getEmployeePrimeId() : 0,
                    "firstName",        emp.getFirstName()     != null ? emp.getFirstName()    : "",
                    "lastName",        emp.getLastName()     != null ? emp.getLastName()    : "",
                    "role",      emp.getRole()   != null ? emp.getRole()   : ""

            ));

        } catch (DisabledException e) {
            logger.warn("Staff account is disabled: {}", staffMobile);
            return ResponseEntity.status(403).body(Map.of("error", "Account is disabled. Contact HR."));
        } catch (LockedException e) {
            logger.warn("Staff account is locked: {}", staffMobile);
            return ResponseEntity.status(403).body(Map.of("error", "Account is locked. Contact HR."));
        } catch (BadCredentialsException e) {
            logger.warn("Staff login failed - invalid credentials for staffMobile: {}", staffMobile);
            return ResponseEntity.status(401).body(Map.of("error", "Invalid staffMobile or password"));
        } catch (Exception e) {
            logger.error("Unexpected error during Staff login for: {}", staffMobile, e);
            return ResponseEntity.status(500).body(Map.of("error", "Authentication error - please try again later"));
        }
    }

    // â”€â”€ POST /api/Staff/auth/refresh â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(HttpServletRequest request,
                                     HttpServletResponse response) {

        logger.info("Staff token refresh request received");

        String refreshToken = null;
        if (request.getCookies() != null) {
            for (jakarta.servlet.http.Cookie cookie : request.getCookies()) {
                if (REFRESH_COOKIE.equals(cookie.getName())) {
                    refreshToken = cookie.getValue();
                    break;
                }
            }
        }

        if (refreshToken == null) {
            logger.warn("Staff refresh attempt with no {} cookie", REFRESH_COOKIE);
            return ResponseEntity.status(401).body(Map.of("error", "Refresh token missing"));
        }

        try {
            String staffMobile = jwtUtil.extractUsername(refreshToken);
            UserDetails userDetails = staffUserDetailsService.loadUserByUsername(staffMobile);

            if (!jwtUtil.validateToken(refreshToken, userDetails)) {
                logger.warn("Invalid or expired Staff refresh token for: {}", staffMobile);
                return ResponseEntity.status(401).body(Map.of("error", "Refresh token invalid or expired"));
            }

            String newAccessToken = jwtUtil.generateToken(userDetails);

            response.addHeader(HttpHeaders.SET_COOKIE,
                    buildCookie(ACCESS_COOKIE, newAccessToken, "/", accessTokenExpiration).toString());

            logger.info("Staff access token refreshed for: {}", staffMobile);
            return ResponseEntity.ok(Map.of("message", "Token refreshed"));

        } catch (Exception e) {
            logger.error("Error during Staff token refresh", e);
            return ResponseEntity.status(401).body(Map.of("error", "Token refresh failed"));
        }
    }

    // â”€â”€ POST /api/Staff/auth/logout â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletResponse response) {

        logger.info("Staff logout - clearing auth cookies");

        response.addHeader(HttpHeaders.SET_COOKIE, clearCookie(ACCESS_COOKIE,  "/").toString());
        response.addHeader(HttpHeaders.SET_COOKIE, clearCookie(REFRESH_COOKIE, "/").toString());

        logger.info("Staff logout successful");
        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
    }
}