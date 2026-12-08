package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.entity.Misafir;
import com.otel.otel_rezervasyon.service.MisafirService;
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

    @PostMapping
    public Misafir ekle(@RequestBody Misafir misafir) {
        return service.kaydet(misafir);
    }
}
