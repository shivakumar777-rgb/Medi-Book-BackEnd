package com.medibook.controller;

import com.medibook.dto.RegisterDto;
import com.medibook.dto.LoginDto;
import com.medibook.model.User;
import com.medibook.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    // -------- Register Endpoint --------
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDto dto) {
        try {
            User user = new User();
            user.setUsername(dto.getUsername());
            user.setFullName(dto.getFullName());
            user.setEmail(dto.getEmail());
            user.setPassword(passwordEncoder.encode(dto.getPassword()));

            User savedUser = userService.registerUser(user);
            return ResponseEntity.ok("User registered successfully with ID: " + savedUser.getId());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }

    // -------- Login Endpoint --------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto dto) {
        try {
            // Use existing loginUser method from service
            User user = userService.loginUser(dto.getUsername(), dto.getPassword());
            return ResponseEntity.ok("Login successful for user: " + user.getUsername());
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }
}
