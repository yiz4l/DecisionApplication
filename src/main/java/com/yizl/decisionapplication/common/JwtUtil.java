package com.yizl.decisionapplication.common;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

public class JwtUtil {
    private static final String SECRET = "secrete-key";
    private static final long EXPIRE = 60 * 60 * 1000;

    public static String generateToken(String username, String role){
        Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    public static Date getExpireTime(){
        return new Date(System.currentTimeMillis() + EXPIRE);
    }
}
