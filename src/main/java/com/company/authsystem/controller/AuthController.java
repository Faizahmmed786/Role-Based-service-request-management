package com.company.authsystem.controller;

import org.springframework.web.bind.annotation.*;

import com.company.authsystem.dto.*;
import com.company.authsystem.entity.User;
import com.company.authsystem.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest req) {
        return service.register(req);
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }
}