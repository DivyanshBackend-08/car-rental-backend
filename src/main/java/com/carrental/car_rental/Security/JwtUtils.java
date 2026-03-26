package com.carrental.car_rental.Security;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils 
{
    @Value("${app.jwt.secret}")
    private String jwtSecret;
 
    @Value("${app.jwt.expiration}")
    private long jwtExpiration; 
 
    public String generateToken(String email) 
    {
        return Jwts.builder()
                .setSubject(email)                        
                .setIssuedAt(new Date())                  
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) 
                .compact();                             
    }
 
    public String getEmailFromToken(String token) 
    {
        return parseClaims(token).getSubject();
    }
 
    public boolean validateToken(String token) 
    {
        try {
            parseClaims(token); 
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
 
    private Claims parseClaims(String token) 
    {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
 
    private Key getSigningKey() 
    {
        byte[] keyBytes = Decoders.BASE64.decode(
                java.util.Base64.getEncoder().encodeToString(jwtSecret.getBytes())
        );
        return Keys.hmacShaKeyFor(keyBytes);
    }    
}
