package com.example.jwtapp.controller;

import com.example.jwtapp.dto.LoginRequest;
import com.example.jwtapp.dto.RegisterRequest;
import com.example.jwtapp.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request){

        return authService.register(request);

    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request){

        return authService.login(request);

    }

}