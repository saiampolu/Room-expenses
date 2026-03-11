package com.kafka.authservice.service;

import com.kafka.authservice.dto.LoginRequest;
import com.kafka.authservice.dto.LoginResponse;
import com.kafka.authservice.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuthService {
    @Autowired
    JwtUtil jwtUtil;

    public ResponseEntity<?> doAuthentication(LoginRequest request){
        if(!("7981033993".equals(request.getMobilenumber()) && "root".equals(request.getPassword()))){
            return ResponseEntity.notFound().build();
        }
        String access_token = jwtUtil.generateAccessToken(request.getMobilenumber(),"Admin","user123");
        String refresh_token = jwtUtil.generateRefreshToken(request.getMobilenumber());
        HttpHeaders headers = new HttpHeaders();
        headers.add("access_token",access_token);
        headers.add("refresh_token", refresh_token);
        return ResponseEntity.ok().headers(headers).body(LoginResponse.builder()
                .status(1)
                .message("Success")
                .userId("user123")
                .user_name("user")
                .mobilenumber(request.getMobilenumber())
                .address("Hyderabad")
                .userType("employee")
                .role("Admin").build());

        // After successful login (generate Access_Token and Refresh_token)
    }
}
