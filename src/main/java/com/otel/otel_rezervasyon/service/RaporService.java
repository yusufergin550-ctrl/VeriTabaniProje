package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.repository.VeritabaniNesneRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class RaporService {

    private final VeritabaniNesneRepository veritabaniNesneRepository;

    public RaporService(VeritabaniNesneRepository veritabaniNesneRepository) {
        this.veritabaniNesneRepository = veritabaniNesneRepository;
    }

    public List<Map<String, Object>> bosOdalariGetir(
            LocalDate giris,
            LocalDate cikis,
            Long odaTipiId) {
        if (giris == null || cikis == null || !cikis.isAfter(giris)) {
            throw new IllegalArgumentException(
                    "Cikis tarihi giris tarihinden sonra olmalidir");
        }
        return veritabaniNesneRepository.bosOdalariGetir(giris, cikis, odaTipiId);
    }

    public Map<String, Object> aylikRapor(int yil, int ay) {
        if (yil < 2000 || ay < 1 || ay > 12) {
            throw new IllegalArgumentException("Gecersiz yil veya ay");
        }
        return veritabaniNesneRepository.aylikDolulukGelirRaporu(yil, ay);
    }

    public List<Map<String, Object>> bugunGirisCikis() {
        return veritabaniNesneRepository.bugunGirisCikisView();
    }

    public List<Map<String, Object>> odaDurumlari() {
        return veritabaniNesneRepository.odaDurumView();
    }
}
