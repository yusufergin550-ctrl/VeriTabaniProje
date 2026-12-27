package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.PersonelIstek;
import com.otel.otel_rezervasyon.entity.Personel;
import com.otel.otel_rezervasyon.service.PersonelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personel")
public class PersonelController {

    private final PersonelService service;

    public PersonelController(PersonelService service) {
        this.service = service;
    }

    @GetMapping
    public List<Personel> listele() {
        return service.tumunuGetir();
    }

    @GetMapping("/{id}")
    public Personel getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Personel olustur(@Valid @RequestBody PersonelIstek istek) {
        return service.olustur(istek);
    }

    @PutMapping("/{id}")
    public Personel guncelle(
            @PathVariable Long id,
            @Valid @RequestBody PersonelIstek istek) {
        return service.guncelle(id, istek);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}
