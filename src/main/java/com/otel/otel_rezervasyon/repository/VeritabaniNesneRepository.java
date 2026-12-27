package com.otel.otel_rezervasyon.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;
import java.util.Map;

@Repository
public class VeritabaniNesneRepository {

    private final JdbcTemplate jdbcTemplate;

    public VeritabaniNesneRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> bosOdalariGetir(
            java.time.LocalDate giris,
            java.time.LocalDate cikis,
            Long odaTipiId) {
        return jdbcTemplate.queryForList(
                "CALL sp_bos_odalar(?, ?, ?)",
                Date.valueOf(giris),
                Date.valueOf(cikis),
                odaTipiId
        );
    }

    public Map<String, Object> konaklamaToplamHesapla(Long konaklamaId) {
        List<Map<String, Object>> sonuc = jdbcTemplate.queryForList(
                "CALL sp_konaklama_toplam_hesapla(?)",
                konaklamaId
        );
        return sonuc.isEmpty() ? Map.of() : sonuc.get(0);
    }

    public Map<String, Object> checkoutYap(
            Long konaklamaId,
            String odemeTuru,
            Long personelId) {
        List<Map<String, Object>> sonuc = jdbcTemplate.queryForList(
                "CALL sp_checkout(?, ?, ?)",
                konaklamaId,
                odemeTuru,
                personelId
        );
        return sonuc.isEmpty() ? Map.of() : sonuc.get(0);
    }

    public Map<String, Object> aylikDolulukGelirRaporu(int yil, int ay) {
        List<Map<String, Object>> sonuc = jdbcTemplate.queryForList(
                "CALL sp_aylik_doluluk_gelir_raporu(?, ?)",
                yil,
                ay
        );
        return sonuc.isEmpty() ? Map.of() : sonuc.get(0);
    }

    public List<Map<String, Object>> bugunGirisCikisView() {
        return jdbcTemplate.queryForList("SELECT * FROM vw_bugun_giris_cikis");
    }

    public List<Map<String, Object>> odaDurumView() {
        return jdbcTemplate.queryForList("SELECT * FROM vw_oda_durum ORDER BY oda_numarasi");
    }
}
