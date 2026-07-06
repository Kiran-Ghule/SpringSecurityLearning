package com.learning.SpringSecurity.Services;

import com.learning.SpringSecurity.Entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.management.relation.Role;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Set;



@Service
public class JwtService {



    @Value("${jwt.secret.key}")
    private String secretKey;

    public SecretKey getSecretKey() {
        SecretKey key= Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        System.out.println("Key bytes length = " + key.getEncoded().length);
        return key;
    }

    public String generateToken(User user) {
        return Jwts
                .builder()
                .subject(user.getId().toString())
                .claim("Email",user.getEmail())
                .claim("Roles", Set.of("Admin","User"))
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+1000*60))
                .signWith(getSecretKey())
                .compact();
    }

    public Long getUserId(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return Long.parseLong(claims.getSubject());
    }

}
