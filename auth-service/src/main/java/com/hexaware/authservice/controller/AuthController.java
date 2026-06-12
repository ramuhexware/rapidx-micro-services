package com.hexaware.authservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.authservice.dto.AuthResponse;
import com.hexaware.authservice.dto.LoginRequest;
import com.hexaware.authservice.dto.RegisterRequest;
import com.hexaware.authservice.repository.EnabledUserView;
import com.hexaware.authservice.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return service.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return service.login(request);
    }

    @GetMapping("/users/enabled")
    public List<EnabledUserView> enabledUsers() {
        return service.getEnabledUsers();
    }

    @GetMapping("/health")
    public String health() {
        return "auth-service is running";
    }
}