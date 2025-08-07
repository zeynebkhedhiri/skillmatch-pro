package com.skillmatchpro.skillmatchbackend.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // 🔐 Clé secrète utilisée pour signer le token
    private final String SECRET_KEY = "skillmatch-secret-key-that-is-long-enough-1234567890";

    private final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 heure

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    // ✅ Génération du token
    public String generateToken(String userId, String role) {
        return Jwts.builder()
                .setSubject(userId)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ Validation du token
    public boolean isTokenValid(String token) {
        try {
            extractClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    // ✅ Extraction des claims (interne)
    private Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ✅ Récupérer le userId du token
    public String extractUserId(String token) {
        return extractClaims(token).getSubject();
    }

    // ✅ Récupérer le rôle du token
    public String extractRole(String token) {
        return extractClaims(token).get("role", String.class);
    }
}
