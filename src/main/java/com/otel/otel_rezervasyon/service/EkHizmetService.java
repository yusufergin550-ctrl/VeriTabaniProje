package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.EkHizmetIstek;
import com.otel.otel_rezervasyon.entity.EkHizmet;
import com.otel.otel_rezervasyon.repository.EkHizmetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EkHizmetService {

    private final EkHizmetRepository repository;

    public EkHizmetService(EkHizmetRepository repository) {
        this.repository = repository;
    }

    public List<EkHizmet> tumunuGetir() {
        return repository.findAll();
    }

    public EkHizmet getir(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ek hizmet bulunamadi"));
    }

    public EkHizmet olustur(EkHizmetIstek istek) {
        EkHizmet h = new EkHizmet();
        h.setHizmetAdi(istek.hizmetAdi());
        h.setBirimFiyat(istek.birimFiyat());
        return repository.save(h);
    }

    public EkHizmet guncelle(Long id, EkHizmetIstek istek) {
        EkHizmet h = getir(id);
        h.setHizmetAdi(istek.hizmetAdi());
        h.setBirimFiyat(istek.birimFiyat());
        return repository.save(h);
    }

    public void sil(Long id) {
        EkHizmet h = getir(id);
        repository.delete(h);
    }
}
