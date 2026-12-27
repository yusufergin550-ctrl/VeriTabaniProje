package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.SezonFiyatiIstek;
import com.otel.otel_rezervasyon.entity.SezonFiyati;
import com.otel.otel_rezervasyon.service.SezonFiyatiService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sezon-fiyatlari")
public class SezonFiyatiController {

    private final SezonFiyatiService service;

    public SezonFiyatiController(SezonFiyatiService service) {
        this.service = service;
    }

    @GetMapping
    public List<SezonFiyati> listele(
            @RequestParam(required = false) Long odaTipiId) {
        if (odaTipiId != null) {
            return service.odaTipineGoreGetir(odaTipiId);
        }
        return service.tumunuGetir();
    }

    @GetMapping("/{id}")
    public SezonFiyati getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SezonFiyati olustur(@Valid @RequestBody SezonFiyatiIstek istek) {
        return service.olustur(istek);
    }

    @PutMapping("/{id}")
    public SezonFiyati guncelle(
            @PathVariable Long id,
            @Valid @RequestBody SezonFiyatiIstek istek) {
        return service.guncelle(id, istek);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}
