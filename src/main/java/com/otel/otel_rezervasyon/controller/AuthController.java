package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.GirisIstek;
import com.otel.otel_rezervasyon.dto.GirisYanit;
import com.otel.otel_rezervasyon.service.AuthService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public GirisYanit girisYap(
            @Valid @RequestBody GirisIstek istek) {

        return authService.girisYap(istek);
    }
}