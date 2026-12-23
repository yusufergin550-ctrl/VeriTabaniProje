package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.GirisIstek;
import com.otel.otel_rezervasyon.dto.GirisYanit;
import com.otel.otel_rezervasyon.entity.Kullanici;
import com.otel.otel_rezervasyon.repository.KullaniciRepository;
import com.otel.otel_rezervasyon.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class AuthService {

    private final KullaniciRepository kullaniciRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            KullaniciRepository kullaniciRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.kullaniciRepository = kullaniciRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public GirisYanit girisYap(GirisIstek istek) {

        if (istek.sifre().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw gecersizGiris();
        }

        Kullanici kullanici = kullaniciRepository
                .findByKullaniciAdi(istek.kullaniciAdi())
                .orElseThrow(this::gecersizGiris);

        if (!passwordEncoder.matches(
                istek.sifre(), kullanici.getSifreHash())) {

            throw gecersizGiris();
        }

        if (!List.of("MISAFIR", "RESEPSIYON", "YONETICI")
                .contains(kullanici.getRol())) {

            throw gecersizGiris();
        }

        String token = jwtService.tokenOlustur(
                kullanici.getKullaniciAdi(),
                kullanici.getRol()
        );

        return new GirisYanit(
                token,
                kullanici.getKullaniciAdi(),
                kullanici.getRol()
        );
    }

    private ResponseStatusException gecersizGiris() {
        return new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Kullanici adi veya sifre hatali"
        );
    }
}