package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.entity.User;
import com.skillforge.skillgap_analyzer.dto.LoginRequest;
import com.skillforge.skillgap_analyzer.repository.UserRepository;
import com.skillforge.skillgap_analyzer.dto.RegisterVerifyRequest;
import com.skillforge.skillgap_analyzer.service.OtpService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final OtpService otpService;
    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthController(OtpService otpService,
                          UserRepository userRepository) {
        this.otpService = otpService;
        this.userRepository = userRepository;
    }

    // STEP 1: SEND OTP
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestParam String email) {
        
        if(!email.contains("@") || !email.endsWith(".com")){
            return ResponseEntity
                     .badRequest()
                     .body("Invalid email format. Use example@gmail.com");
        }

        if (userRepository.findByEmail(email).isPresent()) {
            return ResponseEntity.badRequest().body("User already exists");
        }

        otpService.generateAndSendOtp(email);
        return ResponseEntity.ok("OTP sent to email");
    }

    // STEP 2: VERIFY OTP & CREATE USER
   @PostMapping("/verify-otp")
public ResponseEntity<String> verifyOtp(
        @RequestBody RegisterVerifyRequest request
) {
    boolean verified = otpService.verifyOtp(
            request.getEmail(),
            request.getOtp()
    );

    if (!verified) {
        return ResponseEntity.badRequest().body("Invalid or expired OTP");
    }

    User user = new User();
    user.setName(request.getName());
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword())); // later encrypt

    userRepository.save(user);

    return ResponseEntity.ok("User registered successfully");
}

   @PostMapping("/login")
   public ResponseEntity<?> login(@RequestBody LoginRequest request) {
       
       
       return userRepository.findByEmail(request.getEmail())
          .map(user -> {
            if(passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
            )){
                return ResponseEntity.ok(user);
            }

            return ResponseEntity
                .badRequest()
                .body("Invalid Password");
          })
          .orElse(
            ResponseEntity
              .badRequest()
              .body("User not Found")
          );
    }

   @PostMapping("/admin-login")
public ResponseEntity<?> adminLogin(
        @RequestBody LoginRequest request
) {

    return userRepository.findByEmail(request.getEmail())
        .map(user -> {

            if (!"ADMIN".equals(user.getRole())) {
                return ResponseEntity
                        .badRequest()
                        .body("Not an admin account");
            }

            if (passwordEncoder.matches(
                    request.getPassword(),
                    user.getPassword()
            )) {

                return ResponseEntity.ok(
                    java.util.Map.of(
                        "id", user.getId(),
                        "email", user.getEmail(),
                        "name", user.getName(),
                        "role", user.getRole()
                    )
                );
            }

            return ResponseEntity
                    .badRequest()
                    .body("Invalid Password");

        })
        .orElse(
            ResponseEntity
                .badRequest()
                .body("Admin not Found")
        );
    } 
   
}
