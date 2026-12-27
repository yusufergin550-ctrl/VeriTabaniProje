package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.entity.IslemLog;
import com.otel.otel_rezervasyon.repository.IslemLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IslemLogService {

    private final IslemLogRepository repository;

    public IslemLogService(IslemLogRepository repository) {
        this.repository = repository;
    }

    public List<IslemLog> tumunuGetir(String tabloAdi) {
        if (tabloAdi != null && !tabloAdi.isBlank()) {
            return repository.findByTabloAdiOrderByTarihDesc(tabloAdi);
        }
        return repository.findAllByOrderByTarihDesc();
    }
}
