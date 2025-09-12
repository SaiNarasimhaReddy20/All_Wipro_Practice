package com.example.security;



import java.util.Date;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    // Use a strong secret key (ideally from environment variable in production)
    private final String SECRET_KEY = "playStoreSecretKey2023ThisIsAVeryLongSecretKeyForJWT";

    // ================== Generate Token ==================
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)                  // username as subject
                .claim("role", role)                   // custom role claim
                .setIssuedAt(new Date(System.currentTimeMillis()))                // issued now
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour expiry
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS256) // sign with HS256
                .compact();
    }

    // ================== Extract Claims ==================
    public String getUsernameFromToken(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public String getRoleFromToken(String token) {
        return extractClaim(token, claims -> claims.get("role", String.class));
    }

    // ================== Validate Token ==================
    public boolean validateToken(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // ================== Helper Methods ==================
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                   .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()))
                   .build()
                   .parseClaimsJws(token)
                   .getBody();
    }
}
