package com.skillmatchpro.skillmatchbackend.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

public class JwtTokenGenerator {

    private static final String SECRET_KEY = "skillmatch-secret-key-that-is-long-enough-1234567890";

    public static void main(String[] args) {
        Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

        String jwt = Jwts.builder()
                .setSubject("admin-user-id-123")
                .claim("role", "ADMIN")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10h
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

        System.out.println("Token JWT ADMIN généré :");
        System.out.println(jwt);
    }
}
