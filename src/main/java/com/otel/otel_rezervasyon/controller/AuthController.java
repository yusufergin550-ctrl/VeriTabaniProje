package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.GirisIstek;
import com.otel.otel_rezervasyon.dto.GirisYanit;
import com.otel.otel_rezervasyon.dto.KayitIstek;
import com.otel.otel_rezervasyon.service.AuthService;
import com.otel.otel_rezervasyon.service.KayitService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final KayitService kayitService;

    public AuthController(
            AuthService authService,
            KayitService kayitService) {

        this.authService = authService;
        this.kayitService = kayitService;
    }

    @PostMapping("/login")
    public GirisYanit girisYap(
            @Valid @RequestBody GirisIstek istek) {

        return authService.girisYap(istek);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void kayitOl(
            @Valid @RequestBody KayitIstek istek) {

        kayitService.kayitOl(istek);
    }
}