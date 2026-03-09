package com.kafka.authservice.controller;

import com.kafka.authservice.dto.LoginRequest;
import com.kafka.authservice.dto.LoginResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {

    @PostMapping("/login")
    public LoginResponse doLogin(@RequestBody LoginRequest loginRequest){
        return LoginResponse.builder()
                .userId(12)
                .user_name("John Wick")
                .role("Manager")
                .userType("Employee")
                .mobilenumber(loginRequest.getMobilenumber())
                .address("San fransico")
                .build();
    }
}
