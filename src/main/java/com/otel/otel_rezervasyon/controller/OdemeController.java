package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.OdemeIstek;
import com.otel.otel_rezervasyon.entity.Odeme;
import com.otel.otel_rezervasyon.service.OdemeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/odemeler")
public class OdemeController {

    private final OdemeService service;

    public OdemeController(OdemeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Odeme> listele() {
        return service.tumunuGetir();
    }

    @GetMapping("/konaklama/{konaklamaId}")
    public List<Odeme> konaklamayaGoreListele(@PathVariable Long konaklamaId) {
        return service.konaklamayaGoreGetir(konaklamaId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Odeme olustur(@Valid @RequestBody OdemeIstek istek) {
        return service.olustur(istek);
    }
}
