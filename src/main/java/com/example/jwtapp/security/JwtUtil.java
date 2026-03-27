package com.example.jwtapp.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET = "mysupersecretkeymysupersecretkey";

    // Generate JWT Token
    public String generateToken(String email){

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
                .compact();
    }

    // Extract username (email)
    public String extractUsername(String token){

        return extractAllClaims(token).getSubject();
    }

    // Extract expiration
    public Date extractExpiration(String token){

        return extractAllClaims(token).getExpiration();
    }

    // Extract claims
    private Claims extractAllClaims(String token){

        return Jwts.parserBuilder()
                .setSigningKey(SECRET.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Check token expired or not
    private boolean isTokenExpired(String token){

        return extractExpiration(token).before(new Date());
    }


    public boolean validateToken(String token, String username){

        String extractedUsername = extractUsername(token);

        return extractedUsername.equals(username) && !isTokenExpired(token);
    }

}