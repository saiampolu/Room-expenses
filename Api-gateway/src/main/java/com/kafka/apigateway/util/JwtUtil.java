package com.kafka.apigateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {
    private final static String secretkey = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public boolean validateToken(String token){
        byte[] keybytes = secretkey.getBytes();
        Key key = Keys.hmacShaKeyFor(keybytes);
        try{
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        }catch (Exception ex){
            System.out.println(ex);
            return false;
        }
    }

    public Claims getClaims(String token){
        return Jwts.parser().setSigningKey(secretkey).parseClaimsJws(token).getBody();
    }
}
