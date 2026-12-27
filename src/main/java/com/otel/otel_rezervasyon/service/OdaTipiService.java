package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.OdaTipiIstek;
import com.otel.otel_rezervasyon.entity.OdaTipi;
import com.otel.otel_rezervasyon.repository.OdaTipiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OdaTipiService {

    private final OdaTipiRepository repository;

    public OdaTipiService(OdaTipiRepository repository) {
        this.repository = repository;
    }

    public List<OdaTipi> tumunuGetir() {
        return repository.findAll();
    }

    public OdaTipi getir(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Oda tipi bulunamadi"));
    }

    public OdaTipi olustur(OdaTipiIstek istek) {
        OdaTipi odaTipi = new OdaTipi(
                istek.ad(),
                istek.aciklama(),
                istek.kapasite(),
                istek.temelFiyat()
        );
        return repository.save(odaTipi);
    }

    public OdaTipi guncelle(Long id, OdaTipiIstek istek) {
        OdaTipi odaTipi = getir(id);
        odaTipi.setAd(istek.ad());
        odaTipi.setAciklama(istek.aciklama());
        odaTipi.setKapasite(istek.kapasite());
        odaTipi.setTemelFiyat(istek.temelFiyat());
        return repository.save(odaTipi);
    }

    public void sil(Long id) {
        OdaTipi odaTipi = getir(id);
        repository.delete(odaTipi);
    }
}
