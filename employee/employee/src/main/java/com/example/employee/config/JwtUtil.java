
package com.example.employee.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtil {

    private final Key key;

    public JwtUtil(@Value("${jwt.secret}") String secret) {
        // Use secret bytes; in production use stronger key management
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(Long clientId, Map<String, Object> extraClaims, long ttlMillis) {
        JwtBuilder b = Jwts.builder()
                .setSubject(String.valueOf(clientId))
                .addClaims(extraClaims)
                .setIssuedAt(new Date())
                .signWith(key, SignatureAlgorithm.HS256);
        if (ttlMillis > 0) {
            b.setExpiration(new Date(System.currentTimeMillis() + ttlMillis));
        }
        return b.compact();
    }

    public Claims validateToken(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }
}
