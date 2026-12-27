package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.MisafirRezervasyonIstek;
import com.otel.otel_rezervasyon.dto.RezervasyonIstek;
import com.otel.otel_rezervasyon.entity.Kullanici;
import com.otel.otel_rezervasyon.entity.Misafir;
import com.otel.otel_rezervasyon.entity.Oda;
import com.otel.otel_rezervasyon.entity.Rezervasyon;
import com.otel.otel_rezervasyon.exception.CakismaException;
import com.otel.otel_rezervasyon.repository.KullaniciRepository;
import com.otel.otel_rezervasyon.repository.MisafirRepository;
import com.otel.otel_rezervasyon.repository.OdaRepository;
import com.otel.otel_rezervasyon.repository.RezervasyonRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RezervasyonService {

    private final RezervasyonRepository rezervasyonRepository;
    private final MisafirRepository misafirRepository;
    private final OdaRepository odaRepository;
    private final KullaniciRepository kullaniciRepository;

    public RezervasyonService(RezervasyonRepository rezervasyonRepository,
                              MisafirRepository misafirRepository,
                              OdaRepository odaRepository,
                              KullaniciRepository kullaniciRepository) {
        this.rezervasyonRepository = rezervasyonRepository;
        this.misafirRepository = misafirRepository;
        this.odaRepository = odaRepository;
        this.kullaniciRepository = kullaniciRepository;
    }

    public List<Rezervasyon> tumunuGetir() {
        return rezervasyonRepository.findAll();
    }

    public Rezervasyon getir(Long id) {
        return rezervasyonRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rezervasyon bulunamadi"));
    }

    public List<Rezervasyon> misafirinRezervasyonlari(Long misafirId) {
        return rezervasyonRepository.findByMisafirId(misafirId);
    }

    public List<Rezervasyon> kullanicininRezervasyonlari(String kullaniciAdi) {
        Long misafirId = misafirIdGetir(kullaniciAdi);
        return rezervasyonRepository.findByMisafirId(misafirId);
    }

    public Rezervasyon olustur(RezervasyonIstek istek) {
        return rezervasyonKaydet(istek.getMisafirId(), istek);
    }

    public Rezervasyon misafirIcinOlustur(
            String kullaniciAdi,
            MisafirRezervasyonIstek istek) {
        Long misafirId = misafirIdGetir(kullaniciAdi);
        RezervasyonIstek rezIstek = new RezervasyonIstek();
        rezIstek.setMisafirId(misafirId);
        rezIstek.setOdaId(istek.odaId());
        rezIstek.setGirisTarihi(istek.girisTarihi());
        rezIstek.setCikisTarihi(istek.cikisTarihi());
        rezIstek.setKisiSayisi(istek.kisiSayisi());
        return rezervasyonKaydet(misafirId, rezIstek);
    }

    public Rezervasyon onayla(Long id) {
        Rezervasyon rezervasyon = getir(id);
        if ("IPTAL".equals(rezervasyon.getDurum())
                || "TAMAMLANDI".equals(rezervasyon.getDurum())) {
            throw new IllegalArgumentException(
                    "Iptal edilmis veya tamamlanmis rezervasyon onaylanamaz");
        }
        rezervasyon.setDurum("ONAYLI");
        return rezervasyonRepository.save(rezervasyon);
    }

    public Rezervasyon iptalEt(Long id) {
        Rezervasyon rezervasyon = getir(id);
        rezervasyon.setDurum("IPTAL");
        return rezervasyonRepository.save(rezervasyon);
    }

    public Rezervasyon misafirIcinIptalEt(Long id, String kullaniciAdi) {
        Long misafirId = misafirIdGetir(kullaniciAdi);
        Rezervasyon rezervasyon = getir(id);
        if (!rezervasyon.getMisafir().getId().equals(misafirId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Sadece kendi rezervasyonunuzu iptal edebilirsiniz");
        }
        rezervasyon.setDurum("IPTAL");
        return rezervasyonRepository.save(rezervasyon);
    }

    public void sil(Long id) {
        Rezervasyon rezervasyon = getir(id);
        rezervasyonRepository.delete(rezervasyon);
    }

    private Rezervasyon rezervasyonKaydet(Long misafirId, RezervasyonIstek istek) {
        if (istek.getGirisTarihi() == null ||
                istek.getCikisTarihi() == null ||
                !istek.getCikisTarihi().isAfter(istek.getGirisTarihi())) {
            throw new IllegalArgumentException(
                    "Cikis tarihi giris tarihinden sonra olmalidir");
        }
        Misafir misafir = misafirRepository.findById(misafirId)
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

    private Long misafirIdGetir(String kullaniciAdi) {
        Kullanici kullanici = kullaniciRepository.findByKullaniciAdi(kullaniciAdi)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Kullanici bulunamadi"));
        if (kullanici.getMisafirId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Bu hesap bir misafire bagli degil");
        }
        return kullanici.getMisafirId();
    }

    private RuntimeException cakismayaCevir(DataAccessException e) {
        Throwable neden = e;
        while (neden != null) {
            String mesaj = neden.getMessage();
            if (mesaj != null && mesaj.contains("zaten rezerve edilmis")) {
                return new CakismaException(
                        "Bu oda secilen tarihlerde zaten rezerve edilmis");
            }
            neden = neden.getCause();
        }
        return e;
    }
}
