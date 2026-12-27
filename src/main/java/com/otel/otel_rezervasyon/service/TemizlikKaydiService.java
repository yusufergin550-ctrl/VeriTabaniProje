package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.dto.TemizlikKaydiIstek;
import com.otel.otel_rezervasyon.entity.Oda;
import com.otel.otel_rezervasyon.entity.Personel;
import com.otel.otel_rezervasyon.entity.TemizlikKaydi;
import com.otel.otel_rezervasyon.repository.OdaRepository;
import com.otel.otel_rezervasyon.repository.PersonelRepository;
import com.otel.otel_rezervasyon.repository.TemizlikKaydiRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TemizlikKaydiService {

    private final TemizlikKaydiRepository repository;
    private final OdaRepository odaRepository;
    private final PersonelRepository personelRepository;

    public TemizlikKaydiService(
            TemizlikKaydiRepository repository,
            OdaRepository odaRepository,
            PersonelRepository personelRepository) {
        this.repository = repository;
        this.odaRepository = odaRepository;
        this.personelRepository = personelRepository;
    }

    public List<TemizlikKaydi> tumunuGetir() {
        return repository.findAll();
    }

    public List<TemizlikKaydi> odayaGoreGetir(Long odaId) {
        return repository.findByOdaIdOrderByTarihDesc(odaId);
    }

    @Transactional
    public TemizlikKaydi olustur(TemizlikKaydiIstek istek) {
        Oda oda = odaRepository.findById(istek.odaId())
                .orElseThrow(() -> new IllegalArgumentException("Oda bulunamadi"));
        Personel personel = personelRepository.findById(istek.personelId())
                .orElseThrow(() -> new IllegalArgumentException("Personel bulunamadi"));

        TemizlikKaydi kayit = new TemizlikKaydi();
        kayit.setOda(oda);
        kayit.setPersonel(personel);
        kayit.setDurum(istek.durum());

        if ("TAMAMLANDI".equals(istek.durum()) && "TEMIZLIKTE".equals(oda.getDurum())) {
            oda.setDurum("BOS");
            odaRepository.save(oda);
        }

        return repository.save(kayit);
    }

    @Transactional
    public TemizlikKaydi durumGuncelle(Long id, String yeniDurum) {
        if (!List.of("BEKLIYOR", "TAMAMLANDI").contains(yeniDurum)) {
            throw new IllegalArgumentException("Durum BEKLIYOR veya TAMAMLANDI olmalidir");
        }
        TemizlikKaydi kayit = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Temizlik kaydi bulunamadi"));
        kayit.setDurum(yeniDurum);

        if ("TAMAMLANDI".equals(yeniDurum)) {
            Oda oda = kayit.getOda();
            if ("TEMIZLIKTE".equals(oda.getDurum())) {
                oda.setDurum("BOS");
                odaRepository.save(oda);
            }
        }
        return repository.save(kayit);
    }
}
