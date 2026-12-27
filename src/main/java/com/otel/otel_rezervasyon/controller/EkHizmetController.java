package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.EkHizmetIstek;
import com.otel.otel_rezervasyon.entity.EkHizmet;
import com.otel.otel_rezervasyon.service.EkHizmetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ek-hizmetler")
public class EkHizmetController {

    private final EkHizmetService service;

    public EkHizmetController(EkHizmetService service) {
        this.service = service;
    }

    @GetMapping
    public List<EkHizmet> listele() {
        return service.tumunuGetir();
    }

    @GetMapping("/{id}")
    public EkHizmet getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EkHizmet olustur(@Valid @RequestBody EkHizmetIstek istek) {
        return service.olustur(istek);
    }

    @PutMapping("/{id}")
    public EkHizmet guncelle(
            @PathVariable Long id,
            @Valid @RequestBody EkHizmetIstek istek) {
        return service.guncelle(id, istek);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}
