package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.SezonFiyatiIstek;
import com.otel.otel_rezervasyon.entity.OdaTipi;
import com.otel.otel_rezervasyon.entity.SezonFiyati;
import com.otel.otel_rezervasyon.repository.OdaTipiRepository;
import com.otel.otel_rezervasyon.repository.SezonFiyatiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SezonFiyatiService {

    private final SezonFiyatiRepository repository;
    private final OdaTipiRepository odaTipiRepository;

    public SezonFiyatiService(
            SezonFiyatiRepository repository,
            OdaTipiRepository odaTipiRepository) {
        this.repository = repository;
        this.odaTipiRepository = odaTipiRepository;
    }

    public List<SezonFiyati> tumunuGetir() {
        return repository.findAll();
    }

    public List<SezonFiyati> odaTipineGoreGetir(Long odaTipiId) {
        return repository.findByOdaTipiIdOrderByBaslangicTarihiAsc(odaTipiId);
    }

    public SezonFiyati getir(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sezon fiyati bulunamadi"));
    }

    public SezonFiyati olustur(SezonFiyatiIstek istek) {
        tarihKontrol(istek);
        OdaTipi odaTipi = odaTipiRepository.findById(istek.odaTipiId())
                .orElseThrow(() -> new IllegalArgumentException("Oda tipi bulunamadi"));

        SezonFiyati sf = new SezonFiyati();
        sf.setOdaTipi(odaTipi);
        sf.setBaslangicTarihi(istek.baslangicTarihi());
        sf.setBitisTarihi(istek.bitisTarihi());
        sf.setGecelikFiyat(istek.gecelikFiyat());
        return repository.save(sf);
    }

    public SezonFiyati guncelle(Long id, SezonFiyatiIstek istek) {
        tarihKontrol(istek);
        SezonFiyati sf = getir(id);
        OdaTipi odaTipi = odaTipiRepository.findById(istek.odaTipiId())
                .orElseThrow(() -> new IllegalArgumentException("Oda tipi bulunamadi"));

        sf.setOdaTipi(odaTipi);
        sf.setBaslangicTarihi(istek.baslangicTarihi());
        sf.setBitisTarihi(istek.bitisTarihi());
        sf.setGecelikFiyat(istek.gecelikFiyat());
        return repository.save(sf);
    }

    public void sil(Long id) {
        SezonFiyati sf = getir(id);
        repository.delete(sf);
    }

    private void tarihKontrol(SezonFiyatiIstek istek) {
        if (istek.bitisTarihi().isBefore(istek.baslangicTarihi())) {
            throw new IllegalArgumentException(
                    "Bitis tarihi baslangic tarihinden once olamaz");
        }
    }
}
