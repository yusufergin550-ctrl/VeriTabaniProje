
package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.entity.Misafir;
import com.otel.otel_rezervasyon.service.MisafirService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/misafirler")
public class MisafirController {

    private final MisafirService service;

    public MisafirController(MisafirService service) {
        this.service = service;
    }

    @GetMapping
    public List<Misafir> listele() {
        return service.tumunuGetir();
    }

    @GetMapping("/{id}")
    public Misafir getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Misafir ekle(@RequestBody Misafir misafir) {
        return service.kaydet(misafir);
    }

    @PutMapping("/{id}")
    public Misafir guncelle(@PathVariable Long id, @RequestBody Misafir misafir) {
        return service.guncelle(id, misafir);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}
