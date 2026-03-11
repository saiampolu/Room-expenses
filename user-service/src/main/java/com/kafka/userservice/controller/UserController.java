package com.kafka.userservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpRequest;

@RestController
@RequestMapping("user")
public class UserController {

    @GetMapping("/test")
    public String getTest(@RequestHeader("X-User") String user, @RequestHeader("X-Role") String role){

        return user + " "+ role;
    }
}
