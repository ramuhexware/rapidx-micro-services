package com.hexaware.authservice.dto;

public record AuthResponse( String username, String message, String roleName, String token ) { 
}