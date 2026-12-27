package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.CheckInIstek;
import com.otel.otel_rezervasyon.dto.CheckOutIstek;
import com.otel.otel_rezervasyon.entity.Konaklama;
import com.otel.otel_rezervasyon.entity.Kullanici;
import com.otel.otel_rezervasyon.entity.Personel;
import com.otel.otel_rezervasyon.entity.Rezervasyon;
import com.otel.otel_rezervasyon.repository.KonaklamaRepository;
import com.otel.otel_rezervasyon.repository.KullaniciRepository;
import com.otel.otel_rezervasyon.repository.PersonelRepository;
import com.otel.otel_rezervasyon.repository.RezervasyonRepository;
import com.otel.otel_rezervasyon.repository.VeritabaniNesneRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class KonaklamaService {

    private final KonaklamaRepository konaklamaRepository;
    private final RezervasyonRepository rezervasyonRepository;
    private final PersonelRepository personelRepository;
    private final KullaniciRepository kullaniciRepository;
    private final VeritabaniNesneRepository veritabaniNesneRepository;

    public KonaklamaService(
            KonaklamaRepository konaklamaRepository,
            RezervasyonRepository rezervasyonRepository,
            PersonelRepository personelRepository,
            KullaniciRepository kullaniciRepository,
            VeritabaniNesneRepository veritabaniNesneRepository) {
        this.konaklamaRepository = konaklamaRepository;
        this.rezervasyonRepository = rezervasyonRepository;
        this.personelRepository = personelRepository;
        this.kullaniciRepository = kullaniciRepository;
        this.veritabaniNesneRepository = veritabaniNesneRepository;
    }

    public List<Konaklama> tumunuGetir() {
        return konaklamaRepository.findAll();
    }

    public Konaklama getir(Long id) {
        return konaklamaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Konaklama bulunamadi"));
    }

    public List<Konaklama> kullanicininKonaklamalari(String kullaniciAdi) {
        Kullanici kullanici = kullaniciRepository.findByKullaniciAdi(kullaniciAdi)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Kullanici bulunamadi"));
        if (kullanici.getMisafirId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Bu hesap bir misafire bagli degil");
        }
        return konaklamaRepository
                .findByRezervasyonMisafirIdOrderByGercekGirisDesc(kullanici.getMisafirId());
    }

    @Transactional
    public Konaklama checkIn(CheckInIstek istek, String kullaniciAdi) {
        Rezervasyon rez = rezervasyonRepository.findById(istek.rezervasyonId())
                .orElseThrow(() -> new IllegalArgumentException("Rezervasyon bulunamadi"));

        if ("IPTAL".equals(rez.getDurum()) || "TAMAMLANDI".equals(rez.getDurum())) {
            throw new IllegalArgumentException(
                    "Iptal edilmis veya tamamlanmis rezervasyona check-in yapilamaz");
        }
        if (konaklamaRepository.existsByRezervasyonId(rez.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Bu rezervasyon icin check-in zaten yapilmis");
        }

        Long personelId = istek.personelId();
        if (personelId == null && kullaniciAdi != null) {
            personelId = kullaniciRepository.findByKullaniciAdi(kullaniciAdi)
                    .map(Kullanici::getPersonelId)
                    .orElse(null);
        }

        Personel personel = null;
        if (personelId != null) {
            personel = personelRepository.findById(personelId)
                    .orElseThrow(() -> new IllegalArgumentException("Personel bulunamadi"));
        }

        rez.setDurum("ONAYLI");
        rezervasyonRepository.save(rez);

        Konaklama konaklama = new Konaklama();
        konaklama.setRezervasyon(rez);
        konaklama.setGercekGiris(LocalDateTime.now());
        konaklama.setPersonel(personel);
        // trg_konaklama_checkin tetikleyicisi oda durumunu otomatik DOLU yapar
        return konaklamaRepository.save(konaklama);
    }

    public Map<String, Object> toplamHesapla(Long konaklamaId) {
        return veritabaniNesneRepository.konaklamaToplamHesapla(konaklamaId);
    }

    public Map<String, Object> checkOut(
            Long konaklamaId,
            CheckOutIstek istek,
            String kullaniciAdi) {
        Long personelId = istek.personelId();
        if (personelId == null && kullaniciAdi != null) {
            personelId = kullaniciRepository.findByKullaniciAdi(kullaniciAdi)
                    .map(Kullanici::getPersonelId)
                    .orElse(null);
        }
        // sp_checkout tek transaction icinde calisir; hata olursa ROLLBACK yapar.
        // trg_konaklama_checkout tetikleyicisi oda durumunu TEMIZLIKTE yapar.
        return veritabaniNesneRepository.checkoutYap(
                konaklamaId,
                istek.odemeTuru(),
                personelId
        );
    }
}
