package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.OdaTipiIstek;
import com.otel.otel_rezervasyon.entity.OdaTipi;
import com.otel.otel_rezervasyon.service.OdaTipiService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oda-tipleri")
public class OdaTipiController {

    private final OdaTipiService service;

    public OdaTipiController(OdaTipiService service) {
        this.service = service;
    }

    @GetMapping
    public List<OdaTipi> listele() {
        return service.tumunuGetir();
    }

    @GetMapping("/{id}")
    public OdaTipi getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OdaTipi olustur(@Valid @RequestBody OdaTipiIstek istek) {
        return service.olustur(istek);
    }

    @PutMapping("/{id}")
    public OdaTipi guncelle(
            @PathVariable Long id,
            @Valid @RequestBody OdaTipiIstek istek) {
        return service.guncelle(id, istek);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}
