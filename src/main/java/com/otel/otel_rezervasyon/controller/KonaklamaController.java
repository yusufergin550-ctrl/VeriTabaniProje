package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.CheckInIstek;
import com.otel.otel_rezervasyon.dto.CheckOutIstek;
import com.otel.otel_rezervasyon.entity.Konaklama;
import com.otel.otel_rezervasyon.service.KonaklamaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/konaklamalar")
public class KonaklamaController {

    private final KonaklamaService service;

    public KonaklamaController(KonaklamaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Konaklama> listele() {
        return service.tumunuGetir();
    }

    // Misafirin kendi gecmis konaklamalari
    @GetMapping("/benim")
    public List<Konaklama> benimKonaklamalarim(Authentication authentication) {
        return service.kullanicininKonaklamalari(authentication.getName());
    }

    @GetMapping("/{id}")
    public Konaklama getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @PostMapping("/checkin")
    @ResponseStatus(HttpStatus.CREATED)
    public Konaklama checkIn(
            @Valid @RequestBody CheckInIstek istek,
            Authentication authentication) {
        String kullaniciAdi = authentication != null ? authentication.getName() : null;
        return service.checkIn(istek, kullaniciAdi);
    }

    // Stored Procedure: sp_konaklama_toplam_hesapla
    @GetMapping("/{id}/toplam")
    public Map<String, Object> toplamHesapla(@PathVariable Long id) {
        return service.toplamHesapla(id);
    }

    // Stored Procedure + TRANSACTION: sp_checkout
    @PostMapping("/{id}/checkout")
    public Map<String, Object> checkOut(
            @PathVariable Long id,
            @Valid @RequestBody CheckOutIstek istek,
            Authentication authentication) {
        String kullaniciAdi = authentication != null ? authentication.getName() : null;
        return service.checkOut(id, istek, kullaniciAdi);
    }
}
