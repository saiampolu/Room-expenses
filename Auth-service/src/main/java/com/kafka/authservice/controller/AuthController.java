package com.kafka.authservice.controller;

import com.kafka.authservice.dto.LoginRequest;
import com.kafka.authservice.dto.LoginResponse;
import com.kafka.authservice.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {

    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/login")
    public LoginResponse doLogin(@RequestBody LoginRequest loginRequest){

        String token = jwtUtil.generateToken(loginRequest.getMobilenumber(),"Admin");
        return LoginResponse.builder()
                .userId(12)
                .user_name("John Wick")
                .role("Manager")
                .userType("Employee")
                .mobilenumber(loginRequest.getMobilenumber())
                .address("San fransico")
                .access_token(token)
                .build();
    }
}
