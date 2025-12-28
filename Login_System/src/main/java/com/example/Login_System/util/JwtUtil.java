package com.example.Login_System.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    // Use a strong secret key of at least 256 bits (32 characters minimum)
    private static final String SECRET = "Replace_This_With_Your_Secure_256_Bit_Secret_Key!";

    // Token expiration time: 1 hour
    private static final long EXPIRATION_MS = 3600000;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Generate JWT token containing username as subject, with expiration.
     */
    public String generateToken(String username) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + EXPIRATION_MS);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(getSigningKey())
                .compact();
    }

    /**
     * Extract username (subject) from JWT token.
     */
    public String extractUsername(String token) {
        Claims claims = parseClaims(token);
        return claims.getSubject();
    }

    /**
     * Parse claims from JWT token (USED BY FILTER).
     */
    public Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Validate the given JWT token's signature and expiration.
     */
    public boolean validateToken(String token) {
        try {
            Claims claims = parseClaims(token);
            Date expiry = claims.getExpiration();
            return expiry != null && expiry.after(new Date());
        } catch (JwtException ex) {
            return false;
        }
    }

    /**
     * Check if token is expired.
     */
    public boolean isTokenExpired(String token) {
        try {
            Claims claims = parseClaims(token);
            return claims.getExpiration().before(new Date());
        } catch (Exception e) {
            return true;
        }
    }
}
