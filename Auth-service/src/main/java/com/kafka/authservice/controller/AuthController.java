package com.kafka.authservice.controller;

import com.kafka.authservice.dto.LoginRequest;
import com.kafka.authservice.dto.LoginResponse;
import com.kafka.authservice.redis.RedisService;
import com.kafka.authservice.service.AuthService;
import com.kafka.authservice.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
public class AuthController {

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    AuthService authService;

    @Autowired
    RedisService redisService;

    @PostMapping("/login")
    public ResponseEntity<?> doLogin(@RequestBody LoginRequest loginRequest){

        return authService.doAuthentication(loginRequest);
    }

    @GetMapping("/logout")
    public ResponseEntity<?> doLogout(@RequestHeader("Authorization") String authorization){
        if(authorization.equals("") || authorization == null){
            return ResponseEntity.badRequest().body("Token Missing");
        }
        String token = authorization.substring(7);
        redisService.blacklistToken(token);
        return ResponseEntity.ok("Logged Out");
    }
}
