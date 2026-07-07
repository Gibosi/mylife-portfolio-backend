package com.mylifeportfolio.mylife_portfolio.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    private static SecretKey KEY;

    // Inject from application.properties; falls back to a default for dev
    @Value("${jwt.secret:MyLifePortfolioSecretKeyForJWTAuthentication2026}")
    public void setSecret(String secret) {
        KEY = Keys.hmacShaKeyFor(secret.getBytes());
    }

    public static String generateToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 86_400_000)) // 24h
                .signWith(KEY)
                .compact();
    }

    public static String extractUsername(String token) {
        return parseClaims(token).getSubject();
    }

    public static boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
