package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.service.RaporService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/raporlar")
public class RaporController {

    private final RaporService service;

    public RaporController(RaporService service) {
        this.service = service;
    }

    // Stored Procedure: sp_aylik_doluluk_gelir_raporu
    @GetMapping("/aylik")
    public Map<String, Object> aylikRapor(
            @RequestParam int yil,
            @RequestParam int ay) {
        return service.aylikRapor(yil, ay);
    }

    // View: vw_bugun_giris_cikis
    @GetMapping("/bugun-giris-cikis")
    public List<Map<String, Object>> bugunGirisCikis() {
        return service.bugunGirisCikis();
    }

    // View: vw_oda_durum
    @GetMapping("/oda-durum")
    public List<Map<String, Object>> odaDurumlari() {
        return service.odaDurumlari();
    }
}
