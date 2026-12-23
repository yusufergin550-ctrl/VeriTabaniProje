package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.KayitIstek;
import com.otel.otel_rezervasyon.entity.Misafir;
import com.otel.otel_rezervasyon.entity.Kullanici;
import com.otel.otel_rezervasyon.repository.MisafirRepository;
import com.otel.otel_rezervasyon.repository.KullaniciRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;

import java.nio.charset.StandardCharsets;

@Service
public class KayitService {

    private final MisafirRepository misafirRepository;
    private final KullaniciRepository kullaniciRepository;
    private final PasswordEncoder passwordEncoder;

    public KayitService(
            MisafirRepository misafirRepository,
            KullaniciRepository kullaniciRepository,
            PasswordEncoder passwordEncoder) {

        this.misafirRepository = misafirRepository;
        this.kullaniciRepository = kullaniciRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void kayitOl(KayitIstek istek) {

        if (istek.sifre().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Sifre 72 bayttan uzun olamaz"
            );
        }

        if (kullaniciRepository.existsByKullaniciAdi(istek.kullaniciAdi())
                || misafirRepository.existsByEmail(istek.email())
                || misafirRepository.existsByTcPasaportNo(istek.tcPasaportNo())) {

            throw kayitCakismasi();
        }

        Misafir misafir = new Misafir();

        misafir.setAd(istek.ad());
        misafir.setSoyad(istek.soyad());
        misafir.setTcPasaportNo(istek.tcPasaportNo());
        misafir.setTelefon(istek.telefon());
        misafir.setEmail(istek.email());
        misafir.setDogumTarihi(istek.dogumTarihi());

        try {

            Misafir kaydedilenMisafir =
                    misafirRepository.saveAndFlush(misafir);

            Kullanici kullanici = new Kullanici();

            kullanici.setKullaniciAdi(istek.kullaniciAdi());
            kullanici.setSifreHash(
                    passwordEncoder.encode(istek.sifre())
            );
            kullanici.setRol("MISAFIR");
            kullanici.setMisafirId(kaydedilenMisafir.getId());
            kullanici.setPersonelId(null);

            kullaniciRepository.saveAndFlush(kullanici);

        } catch (DataIntegrityViolationException e) {
            throw kayitCakismasi();
        }
    }

    private ResponseStatusException kayitCakismasi() {
        return new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Kayit bilgileri kullanilamiyor"
        );
    }
}