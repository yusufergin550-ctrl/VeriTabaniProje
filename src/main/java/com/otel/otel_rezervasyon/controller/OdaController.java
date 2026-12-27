package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.dto.OdaIstek;
import com.otel.otel_rezervasyon.entity.Oda;
import com.otel.otel_rezervasyon.service.OdaService;
import com.otel.otel_rezervasyon.service.RaporService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/odalar")
public class OdaController {

    private final OdaService odaService;
    private final RaporService raporService;

    public OdaController(OdaService odaService, RaporService raporService) {
        this.odaService = odaService;
        this.raporService = raporService;
    }

    @GetMapping
    public List<Oda> listele() {
        return odaService.tumunuGetir();
    }

    @GetMapping("/{id}")
    public Oda getir(@PathVariable Long id) {
        return odaService.getir(id);
    }

    // Stored Procedure: sp_bos_odalar
    @GetMapping("/bos")
    public List<Map<String, Object>> bosOdalar(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate giris,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate cikis,
            @RequestParam(required = false) Long odaTipiId) {
        return raporService.bosOdalariGetir(giris, cikis, odaTipiId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Oda olustur(@Valid @RequestBody OdaIstek istek) {
        return odaService.olustur(istek);
    }

    @PutMapping("/{id}")
    public Oda guncelle(
            @PathVariable Long id,
            @Valid @RequestBody OdaIstek istek) {
        return odaService.guncelle(id, istek);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        odaService.sil(id);
    }
}
