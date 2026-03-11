package com.kafka.authservice.util;

import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtil {

    private final String secretkey = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final long EXPIRATION_TIME = 1000*60*60;
    private final long REFRESH_TOKEN_EXPIRATION_TIME = 1000*60*60*24*7;

    public String generateAccessToken(String username, String role, String userId){
        byte[] keybytes = secretkey.getBytes();
        Key key = Keys.hmacShaKeyFor(keybytes);
        return Jwts.builder()
                .setSubject(username)
                .claim("role",role)
                .claim("user-Id",userId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, key)
                .compact();
    }

    public String generateRefreshToken(String username){
        byte[] keybyte = secretkey.getBytes();
        Key key = Keys.hmacShaKeyFor(keybyte);
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+REFRESH_TOKEN_EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, keybyte)
                .compact();
    }
}
