package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.RezervasyonIstek;
import com.otel.otel_rezervasyon.entity.Misafir;
import com.otel.otel_rezervasyon.entity.Oda;
import com.otel.otel_rezervasyon.entity.Rezervasyon;
import com.otel.otel_rezervasyon.exception.CakismaException;
import com.otel.otel_rezervasyon.repository.MisafirRepository;
import com.otel.otel_rezervasyon.repository.OdaRepository;
import com.otel.otel_rezervasyon.repository.RezervasyonRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RezervasyonService {

    private final RezervasyonRepository rezervasyonRepository;
    private final MisafirRepository misafirRepository;
    private final OdaRepository odaRepository;

    public RezervasyonService(RezervasyonRepository rezervasyonRepository,
                              MisafirRepository misafirRepository,
                              OdaRepository odaRepository) {
        this.rezervasyonRepository = rezervasyonRepository;
        this.misafirRepository = misafirRepository;
        this.odaRepository = odaRepository;
    }

    public List<Rezervasyon> tumunuGetir() {
        return rezervasyonRepository.findAll();
    }

    public List<Rezervasyon> misafirinRezervasyonlari(Long misafirId) {
        return rezervasyonRepository.findByMisafirId(misafirId);
    }

    public Rezervasyon olustur(RezervasyonIstek istek) {
if (istek.getGirisTarihi() == null ||
    istek.getCikisTarihi() == null ||
    !istek.getCikisTarihi().isAfter(istek.getGirisTarihi())) {
    throw new IllegalArgumentException("Cikis tarihi giris tarihinden sonra olmalidir");
}
        Misafir misafir = misafirRepository.findById(istek.getMisafirId())
                .orElseThrow(() -> new IllegalArgumentException("Misafir bulunamadi"));
        Oda oda = odaRepository.findById(istek.getOdaId())
                .orElseThrow(() -> new IllegalArgumentException("Oda bulunamadi"));

        Rezervasyon rezervasyon = new Rezervasyon();
        rezervasyon.setMisafir(misafir);
        rezervasyon.setOda(oda);
        rezervasyon.setGirisTarihi(istek.getGirisTarihi());
        rezervasyon.setCikisTarihi(istek.getCikisTarihi());
        rezervasyon.setKisiSayisi(istek.getKisiSayisi());

        try {
            return rezervasyonRepository.save(rezervasyon);
        } catch (DataAccessException e) {
            throw cakismayaCevir(e);
        }
    }

    public Rezervasyon iptalEt(Long id) {
        Rezervasyon rezervasyon = rezervasyonRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rezervasyon bulunamadi"));
        rezervasyon.setDurum("IPTAL");
        return rezervasyonRepository.save(rezervasyon);
    }

    private RuntimeException cakismayaCevir(DataAccessException e) {
        Throwable neden = e;
        while (neden != null) {
            String mesaj = neden.getMessage();
            if (mesaj != null && mesaj.contains("zaten rezerve edilmis")) {
                return new CakismaException("Bu oda secilen tarihlerde zaten rezerve edilmis");
            }
            neden = neden.getCause();
        }
        return e;
    }
}
