package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.KonaklamaHizmetiIstek;
import com.otel.otel_rezervasyon.entity.KonaklamaHizmeti;
import com.otel.otel_rezervasyon.service.KonaklamaHizmetiService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/konaklama-hizmetleri")
public class KonaklamaHizmetiController {

    private final KonaklamaHizmetiService service;

    public KonaklamaHizmetiController(KonaklamaHizmetiService service) {
        this.service = service;
    }

    @GetMapping("/konaklama/{konaklamaId}")
    public List<KonaklamaHizmeti> konaklamayaGoreListele(@PathVariable Long konaklamaId) {
        return service.konaklamayaGoreGetir(konaklamaId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public KonaklamaHizmeti ekle(@Valid @RequestBody KonaklamaHizmetiIstek istek) {
        return service.ekle(istek);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}
