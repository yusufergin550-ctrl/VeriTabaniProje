package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.PersonelIstek;
import com.otel.otel_rezervasyon.entity.Personel;
import com.otel.otel_rezervasyon.repository.PersonelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonelService {

    private final PersonelRepository repository;

    public PersonelService(PersonelRepository repository) {
        this.repository = repository;
    }

    public List<Personel> tumunuGetir() {
        return repository.findAll();
    }

    public Personel getir(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Personel bulunamadi"));
    }

    public Personel olustur(PersonelIstek istek) {
        Personel p = new Personel();
        p.setAd(istek.ad());
        p.setSoyad(istek.soyad());
        p.setGorev(istek.gorev());
        p.setIseGirisTarihi(istek.iseGirisTarihi());
        return repository.save(p);
    }

    public Personel guncelle(Long id, PersonelIstek istek) {
        Personel p = getir(id);
        p.setAd(istek.ad());
        p.setSoyad(istek.soyad());
        p.setGorev(istek.gorev());
        p.setIseGirisTarihi(istek.iseGirisTarihi());
        return repository.save(p);
    }

    public void sil(Long id) {
        Personel p = getir(id);
        repository.delete(p);
    }
}
