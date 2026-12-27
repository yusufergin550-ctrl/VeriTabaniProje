package com.otel.otel_rezervasyon.controller;

import com.otel.otel_rezervasyon.entity.IslemLog;
import com.otel.otel_rezervasyon.service.IslemLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loglar")
public class IslemLogController {

    private final IslemLogService service;

    public IslemLogController(IslemLogService service) {
        this.service = service;
    }

    @GetMapping
    public List<IslemLog> listele(@RequestParam(required = false) String tabloAdi) {
        return service.tumunuGetir(tabloAdi);
    }
}
