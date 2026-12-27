package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.TemizlikKaydiIstek;
import com.otel.otel_rezervasyon.entity.TemizlikKaydi;
import com.otel.otel_rezervasyon.service.TemizlikKaydiService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temizlik-kayitlari")
public class TemizlikKaydiController {

    private final TemizlikKaydiService service;

    public TemizlikKaydiController(TemizlikKaydiService service) {
        this.service = service;
    }

    @GetMapping
    public List<TemizlikKaydi> listele(@RequestParam(required = false) Long odaId) {
        if (odaId != null) {
            return service.odayaGoreGetir(odaId);
        }
        return service.tumunuGetir();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TemizlikKaydi olustur(@Valid @RequestBody TemizlikKaydiIstek istek) {
        return service.olustur(istek);
    }

    @PutMapping("/{id}/durum")
    public TemizlikKaydi durumGuncelle(
            @PathVariable Long id,
            @RequestParam String durum) {
        return service.durumGuncelle(id, durum);
    }
}
