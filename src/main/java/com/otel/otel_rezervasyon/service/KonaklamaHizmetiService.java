package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.KonaklamaHizmetiIstek;
import com.otel.otel_rezervasyon.entity.EkHizmet;
import com.otel.otel_rezervasyon.entity.Konaklama;
import com.otel.otel_rezervasyon.entity.KonaklamaHizmeti;
import com.otel.otel_rezervasyon.repository.EkHizmetRepository;
import com.otel.otel_rezervasyon.repository.KonaklamaHizmetiRepository;
import com.otel.otel_rezervasyon.repository.KonaklamaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class KonaklamaHizmetiService {

    private final KonaklamaHizmetiRepository repository;
    private final KonaklamaRepository konaklamaRepository;
    private final EkHizmetRepository ekHizmetRepository;

    public KonaklamaHizmetiService(
            KonaklamaHizmetiRepository repository,
            KonaklamaRepository konaklamaRepository,
            EkHizmetRepository ekHizmetRepository) {
        this.repository = repository;
        this.konaklamaRepository = konaklamaRepository;
        this.ekHizmetRepository = ekHizmetRepository;
    }

    public List<KonaklamaHizmeti> konaklamayaGoreGetir(Long konaklamaId) {
        return repository.findByKonaklamaId(konaklamaId);
    }

    public KonaklamaHizmeti ekle(KonaklamaHizmetiIstek istek) {
        Konaklama konaklama = konaklamaRepository.findById(istek.konaklamaId())
                .orElseThrow(() -> new IllegalArgumentException("Konaklama bulunamadi"));
        EkHizmet ekHizmet = ekHizmetRepository.findById(istek.ekHizmetId())
                .orElseThrow(() -> new IllegalArgumentException("Ek hizmet bulunamadi"));

        KonaklamaHizmeti kh = new KonaklamaHizmeti();
        kh.setKonaklama(konaklama);
        kh.setEkHizmet(ekHizmet);
        kh.setAdet(istek.adet());
        kh.setTarih(istek.tarih() != null ? istek.tarih() : LocalDate.now());
        return repository.save(kh);
    }

    public void sil(Long id) {
        KonaklamaHizmeti kh = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Konaklama hizmeti bulunamadi"));
        repository.delete(kh);
    }
}
