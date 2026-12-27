package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.OdaIstek;
import com.otel.otel_rezervasyon.entity.Oda;
import com.otel.otel_rezervasyon.entity.OdaTipi;
import com.otel.otel_rezervasyon.repository.OdaRepository;
import com.otel.otel_rezervasyon.repository.OdaTipiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OdaService {

    private final OdaRepository repository;
    private final OdaTipiRepository odaTipiRepository;

    public OdaService(
            OdaRepository repository,
            OdaTipiRepository odaTipiRepository) {
        this.repository = repository;
        this.odaTipiRepository = odaTipiRepository;
    }

    public List<Oda> tumunuGetir() {
        return repository.findAll();
    }

    public Oda getir(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Oda bulunamadi"));
    }

    public Oda kaydet(Oda oda) {
        return repository.save(oda);
    }

    public Oda olustur(OdaIstek istek) {
        OdaTipi odaTipi = odaTipiRepository.findById(istek.odaTipiId())
                .orElseThrow(() -> new IllegalArgumentException("Oda tipi bulunamadi"));

        Oda oda = new Oda();
        oda.setOdaNumarasi(istek.odaNumarasi());
        oda.setKat(istek.kat());
        oda.setDurum(istek.durum() != null ? istek.durum() : "BOS");
        oda.setOdaTipi(odaTipi);
        return repository.save(oda);
    }

    public Oda guncelle(Long id, OdaIstek istek) {
        Oda oda = getir(id);
        OdaTipi odaTipi = odaTipiRepository.findById(istek.odaTipiId())
                .orElseThrow(() -> new IllegalArgumentException("Oda tipi bulunamadi"));

        oda.setOdaNumarasi(istek.odaNumarasi());
        oda.setKat(istek.kat());
        if (istek.durum() != null) {
            oda.setDurum(istek.durum());
        }
        oda.setOdaTipi(odaTipi);
        return repository.save(oda);
    }

    public void sil(Long id) {
        Oda oda = getir(id);
        repository.delete(oda);
    }
}
