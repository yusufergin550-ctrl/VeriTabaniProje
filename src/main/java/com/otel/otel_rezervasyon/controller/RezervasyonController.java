package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.RezervasyonIstek;
import com.otel.otel_rezervasyon.entity.Rezervasyon;
import com.otel.otel_rezervasyon.service.RezervasyonService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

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

    @GetMapping("/misafir/{misafirId}")
    public List<Rezervasyon> misafirinRezervasyonlari(@PathVariable Long misafirId) {
        return service.misafirinRezervasyonlari(misafirId);
    }

    @PostMapping
    public Rezervasyon olustur(@Valid @RequestBody RezervasyonIstek istek) {
        return service.olustur(istek);
    }

    @PutMapping("/{id}/iptal")
    public Rezervasyon iptalEt(@PathVariable Long id) {
        return service.iptalEt(id);
    }
}
