package com.hexaware.authservice.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

 import javax.crypto.SecretKey; 

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.hexaware.authservice.entity.UserAccount;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service 
public class JwtService {

@Value("${app.jwt.secret}")
private String secret;

@Value("${app.jwt.expiration-ms}")
private long expirationMs;

private SecretKey getSigningKey() {
    return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
}

public String generateToken(UserAccount user) {
    Date now = new Date();
    Date expiry = new Date(now.getTime() + expirationMs);

    return Jwts.builder()
            .subject(user.getUsername())
            .claim("role", user.getRoleName())
            .issuedAt(now)
            .expiration(expiry)
            .signWith(getSigningKey())
            .compact();
}

public String extractUsername(String token) {
    return getAllClaims(token).getSubject();
}

public boolean isTokenValid(String token, String username) {
    return username.equals(extractUsername(token)) && !isTokenExpired(token);
}

private boolean isTokenExpired(String token) {
    return getAllClaims(token).getExpiration().before(new Date());
}

private Claims getAllClaims(String token) {
    return Jwts.parser()
            .verifyWith(getSigningKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
}
}