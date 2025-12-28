package com.example.Login_System.controller;

import com.example.Login_System.model.User;
import com.example.Login_System.repository.UserRepository;
import com.example.Login_System.service.TwoFactorService;
import com.example.Login_System.util.JwtUtil;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TwoFactorService twoFactorService;

    public AuthController(JwtUtil jwtUtil,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          TwoFactorService twoFactorService) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.twoFactorService = twoFactorService;
    }

    public record LoginRequest(String email, String password) {}

    public record LoginResponse(
            @JsonProperty("token") String token,
            @JsonProperty("2faRequired") boolean twoFactorRequired,
            @JsonProperty("userId") Long userId,
            @JsonProperty("message") String message
    ) {}

    public record RegisterRequest(String name, String email, String password) {}

    public record TwoFactorRequest(Long userId, String code) {}

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {

        if (userRepository.findByEmail(request.email()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole("ROLE_USER");

        userRepository.save(user);
        logger.info("User registered: {}", user.getEmail());

        return ResponseEntity.ok("User registered");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

        Optional<User> userOpt = userRepository.findByEmail(request.email());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401)
                    .body(new LoginResponse(null, false, null, "Invalid email or password"));
        }

        User user = userOpt.get();

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            logger.warn("Wrong password for {}", request.email());
            return ResponseEntity.status(401)
                    .body(new LoginResponse(null, false, null, "Invalid email or password"));
        }

        // Send OTP with protection against runtime errors
        try {
            twoFactorService.generateAndSendCode(user);
            logger.info("OTP sent to {}", user.getEmail());
        } catch (Exception e) {
            logger.error("Failed to send OTP to {}", user.getEmail(), e);
            return ResponseEntity.status(500)
                    .body(new LoginResponse(null, false, null, "Error sending OTP, try again later"));
        }

        return ResponseEntity.ok(
                new LoginResponse(null, true, user.getId(), "2FA required")
        );
    }

    @PostMapping("/verify-2fa")
    public ResponseEntity<LoginResponse> verifyTwoFactor(@RequestBody TwoFactorRequest request) {

        Optional<User> userOpt = userRepository.findById(request.userId());
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(new LoginResponse(null, false, null, "User not found"));
        }

        User user = userOpt.get();

        boolean ok;
        try {
            ok = twoFactorService.verifyCode(user, request.code());
        } catch (Exception e) {
            logger.error("Error verifying 2FA for {}", user.getEmail(), e);
            return ResponseEntity.status(500)
                    .body(new LoginResponse(null, true, user.getId(), "Error verifying OTP"));
        }

        if (!ok) {
            return ResponseEntity.status(401)
                    .body(new LoginResponse(null, true, user.getId(), "Invalid or expired OTP"));
        }

        String token = jwtUtil.generateToken(user.getEmail());
        logger.info("2FA verified, token issued for {}", user.getEmail());

        return ResponseEntity.ok(
                new LoginResponse(token, false, user.getId(), "Login successful")
        );
    }
}
