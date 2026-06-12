package com.hexaware.authservice.entity;

import jakarta.persistence.*; 
import java.time.LocalDateTime;

@Entity @Table(name = "users") 

public class UserAccount {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(nullable = false, unique = true, name = "username")
private String username;

@Column(nullable = false, name = "password_hash")
private String passwordHash;

@Column(nullable = false, name = "role_name")
private String roleName;

@Column(nullable = false)
private Boolean enabled;

@Column(name = "created_at")
private LocalDateTime createdAt;

public UserAccount() {
}

public UserAccount(Long id, String username, String passwordHash, String roleName, Boolean enabled, LocalDateTime createdAt) {
    this.id = id;
    this.username = username;
    this.passwordHash = passwordHash;
    this.roleName = roleName;
    this.enabled = enabled;
    this.createdAt = createdAt;
}

public Long getId() {
    return id;
}

public String getUsername() {
    return username;
}

public String getPasswordHash() {
    return passwordHash;
}

public String getRoleName() {
    return roleName;
}

public Boolean getEnabled() {
    return enabled;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public void setId(Long id) {
    this.id = id;
}

public void setUsername(String username) {
    this.username = username;
}

public void setPasswordHash(String passwordHash) {
    this.passwordHash = passwordHash;
}

public void setRoleName(String roleName) {
    this.roleName = roleName;
}

public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
}

public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}
}