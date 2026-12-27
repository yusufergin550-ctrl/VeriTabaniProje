package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.MisafirRezervasyonIstek;
import com.otel.otel_rezervasyon.dto.RezervasyonIstek;
import com.otel.otel_rezervasyon.entity.Rezervasyon;
import com.otel.otel_rezervasyon.service.RezervasyonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rezervasyonlar")
public class RezervasyonController {

    private final RezervasyonService service;

    public RezervasyonController(RezervasyonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Rezervasyon> listele() {
        return service.tumunuGetir();
    }

    // Misafirin kendi rezervasyonlari
    @GetMapping("/benim")
    public List<Rezervasyon> benimRezervasyonlarim(Authentication authentication) {
        return service.kullanicininRezervasyonlari(authentication.getName());
    }

    @PostMapping("/benim")
    @ResponseStatus(HttpStatus.CREATED)
    public Rezervasyon misafirOlustur(
            @Valid @RequestBody MisafirRezervasyonIstek istek,
            Authentication authentication) {
        return service.misafirIcinOlustur(authentication.getName(), istek);
    }

    @PutMapping("/{id}/benim-iptal")
    public Rezervasyon misafirIptalEt(
            @PathVariable Long id,
            Authentication authentication) {
        return service.misafirIcinIptalEt(id, authentication.getName());
    }

    @GetMapping("/{id}")
    public Rezervasyon getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @GetMapping("/misafir/{misafirId}")
    public List<Rezervasyon> misafirinRezervasyonlari(@PathVariable Long misafirId) {
        return service.misafirinRezervasyonlari(misafirId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Rezervasyon olustur(@Valid @RequestBody RezervasyonIstek istek) {
        return service.olustur(istek);
    }

    @PutMapping("/{id}/onayla")
    public Rezervasyon onayla(@PathVariable Long id) {
        return service.onayla(id);
    }

    @PutMapping("/{id}/iptal")
    public Rezervasyon iptalEt(@PathVariable Long id) {
        return service.iptalEt(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}
