package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.entity.Misafir;
import com.otel.otel_rezervasyon.repository.MisafirRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MisafirService {

    private final MisafirRepository repository;

    public MisafirService(MisafirRepository repository) {
        this.repository = repository;
    }

    public List<Misafir> tumunuGetir() {
        return repository.findAll();
    }

    public Misafir getir(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Misafir bulunamadi"));
    }

    public Misafir kaydet(Misafir misafir) {
        return repository.save(misafir);
    }

    public Misafir guncelle(Long id, Misafir guncel) {
        Misafir mevcut = getir(id);
        mevcut.setAd(guncel.getAd());
        mevcut.setSoyad(guncel.getSoyad());
        mevcut.setTcPasaportNo(guncel.getTcPasaportNo());
        mevcut.setTelefon(guncel.getTelefon());
        mevcut.setEmail(guncel.getEmail());
        mevcut.setDogumTarihi(guncel.getDogumTarihi());
        return repository.save(mevcut);
    }

    public void sil(Long id) {
        Misafir mevcut = getir(id);
        repository.delete(mevcut);
    }
}
