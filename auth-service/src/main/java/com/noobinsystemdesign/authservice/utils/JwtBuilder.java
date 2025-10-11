package com.noobinsystemdesign.authservice.utils;

import com.noobinsystemdesign.authservice.configurations.SecurityProperties;
import com.noobinsystemdesign.authservice.entities.User;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtBuilder {
    private SecurityProperties securityProperties;

    public String buildToken(User user) {
        return buildToken(user, securityProperties.getExpiration());
    }

    public String buildToken(Map<String, Object> extraClaims, User user) {
        return buildToken(extraClaims, user, securityProperties.getExpiration());
    }

    public String buildToken(User user, long expiration) {
        return buildToken(Map.of(), user, expiration);
    }

    public String buildToken(Map<String, Object> extraClaims, User user, long expiration) {
        return Jwts.builder()
                .setClaims(extraClaims)
                .setSubject(user.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSignInKey() {
        byte[] keyBytes = securityProperties.getSecret().getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
