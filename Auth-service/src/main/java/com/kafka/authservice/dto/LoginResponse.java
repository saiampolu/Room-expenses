package com.kafka.authservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private int status;
    private String message;
    private String userId;
    private String user_name;
    private String mobilenumber;
    private String address;
    private String userType;
    private String role;
    private String access_token;
}
