package com.kafka.authservice.dto;

import lombok.Data;

import java.util.Optional;

@Data
public class LoginRequest {
    private String mobilenumber;
    private String password;
}
