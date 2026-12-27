package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.OdemeIstek;
import com.otel.otel_rezervasyon.entity.Konaklama;
import com.otel.otel_rezervasyon.entity.Odeme;
import com.otel.otel_rezervasyon.repository.KonaklamaRepository;
import com.otel.otel_rezervasyon.repository.OdemeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OdemeService {

    private final OdemeRepository repository;
    private final KonaklamaRepository konaklamaRepository;

    public OdemeService(
            OdemeRepository repository,
            KonaklamaRepository konaklamaRepository) {
        this.repository = repository;
        this.konaklamaRepository = konaklamaRepository;
    }

    public List<Odeme> tumunuGetir() {
        return repository.findAll();
    }

    public List<Odeme> konaklamayaGoreGetir(Long konaklamaId) {
        return repository.findByKonaklamaId(konaklamaId);
    }

    public Odeme olustur(OdemeIstek istek) {
        Konaklama konaklama = konaklamaRepository.findById(istek.konaklamaId())
                .orElseThrow(() -> new IllegalArgumentException("Konaklama bulunamadi"));

        Odeme odeme = new Odeme();
        odeme.setKonaklama(konaklama);
        odeme.setTutar(istek.tutar());
        odeme.setOdemeTuru(istek.odemeTuru());
        return repository.save(odeme);
    }
}
