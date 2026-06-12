package com.hexaware.authservice.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service; 
import org.springframework.web.server.ResponseStatusException;

import com.hexaware.authservice.dto.AuthResponse;
import com.hexaware.authservice.dto.LoginRequest;
import com.hexaware.authservice.dto.RegisterRequest;
import com.hexaware.authservice.entity.UserAccount;
import com.hexaware.authservice.repository.EnabledUserView;
import com.hexaware.authservice.repository.UserAccountRepository;
import com.hexaware.authservice.security.JwtService;

@Service 
public class AuthService {

private final UserAccountRepository repository;
private final PasswordEncoder passwordEncoder;
private final JwtService jwtService;

public AuthService(UserAccountRepository repository, PasswordEncoder passwordEncoder, JwtService jwtService) {
    this.repository = repository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
}

public AuthResponse register(RegisterRequest request) {
    if (repository.existsByUsername(request.username())) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username already exists");
    }

    UserAccount user = new UserAccount();
    user.setUsername(request.username());
    user.setPasswordHash(passwordEncoder.encode(request.password()));
    user.setRoleName(request.roleName());
    user.setEnabled(true);
    user.setCreatedAt(LocalDateTime.now());

    UserAccount saved = repository.save(user);
    String token = jwtService.generateToken(saved);

    return new AuthResponse(saved.getUsername(), "User registered successfully", saved.getRoleName(), token);
}

public AuthResponse login(LoginRequest request) {
    UserAccount user = repository.findByUsername(request.username())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

    if (!Boolean.TRUE.equals(user.getEnabled())) {
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User is disabled");
    }

    if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
    }

    String token = jwtService.generateToken(user);
    return new AuthResponse(user.getUsername(), "Login successful", user.getRoleName(), token);
}

public List<EnabledUserView> getEnabledUsers() {
    return repository.findEnabledUsers();
}
}