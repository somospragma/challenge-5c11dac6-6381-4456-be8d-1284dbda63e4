package com.fintech.backend.pipeline;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class TokenUtils {

    public static final String SECRET_KEY = "secretKey";

    public static String generateToken(Authentication authentication) {
        return Jwts.builder()
           .setSubject(authentication.getName())
           .setExpiration(new Date(System.currentTimeMillis() + 864_000_000))
           .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
           .compact();
    }

    public static Authentication validateToken(String token) {
        Claims claims = Jwts.parser()
           .setSigningKey(SECRET_KEY)
           .parseClaimsJws(token)
           .getBody();
        return new TokenBasedAuthentication(claims.getSubject());
    }
}