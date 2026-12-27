USE otel_rezervasyon;

DROP PROCEDURE IF EXISTS sp_bos_odalar;

DELIMITER $$

CREATE PROCEDURE sp_bos_odalar(
    IN p_giris DATE,
    IN p_cikis DATE,
    IN p_oda_tipi_id BIGINT
)
BEGIN
    IF p_cikis <= p_giris THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Cikis tarihi giris tarihinden sonra olmali';
    END IF;

    SELECT o.id, o.oda_numarasi, o.kat, t.ad AS oda_tipi, t.kapasite, t.temel_fiyat
    FROM odalar o
    JOIN oda_tipleri t ON t.id = o.oda_tipi_id
    WHERE o.durum <> 'BAKIMDA'
      AND (p_oda_tipi_id IS NULL OR o.oda_tipi_id = p_oda_tipi_id)
      AND NOT EXISTS (
          SELECT 1 FROM rezervasyonlar r
          WHERE r.oda_id = o.id
            AND r.durum <> 'IPTAL'
            AND p_giris < r.cikis_tarihi
            AND p_cikis > r.giris_tarihi
      )
    ORDER BY o.oda_numarasi;
END$$

DROP PROCEDURE IF EXISTS sp_konaklama_toplam_hesapla$$

CREATE PROCEDURE sp_konaklama_toplam_hesapla(
    IN p_konaklama_id BIGINT
)
BEGIN
    DECLARE v_oda_tipi_id BIGINT;
    DECLARE v_giris DATE;
    DECLARE v_cikis DATE;
    DECLARE v_tarih DATE;
    DECLARE v_taban_fiyat DECIMAL(10,2);
    DECLARE v_indirim_orani DECIMAL(5,2) DEFAULT 0;
    DECLARE v_gecelik_fiyat DECIMAL(10,2);
    DECLARE v_gecelik_toplam DECIMAL(10,2) DEFAULT 0;
    DECLARE v_indirim_tutari DECIMAL(10,2) DEFAULT 0;
    DECLARE v_hizmet_toplam DECIMAL(10,2) DEFAULT 0;

    IF NOT EXISTS (
        SELECT 1 FROM konaklamalar WHERE id = p_konaklama_id
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Konaklama kaydi bulunamadi';
    END IF;

    SELECT o.oda_tipi_id, r.giris_tarihi,
           r.cikis_tarihi, t.temel_fiyat, COALESCE(r.indirim_orani, 0)
    INTO v_oda_tipi_id, v_giris, v_cikis, v_taban_fiyat, v_indirim_orani
    FROM konaklamalar k
    JOIN rezervasyonlar r ON r.id = k.rezervasyon_id
    JOIN odalar o ON o.id = r.oda_id
    JOIN oda_tipleri t ON t.id = o.oda_tipi_id
    WHERE k.id = p_konaklama_id;

    SET v_tarih = v_giris;

    WHILE v_tarih < v_cikis DO
        SELECT COALESCE(
            (
                SELECT sf.gecelik_fiyat
                FROM sezon_fiyatlari sf
                WHERE sf.oda_tipi_id = v_oda_tipi_id
                  AND v_tarih >= sf.baslangic_tarihi
                  AND v_tarih <= sf.bitis_tarihi
                ORDER BY sf.baslangic_tarihi DESC
                LIMIT 1
            ),
            v_taban_fiyat
        ) INTO v_gecelik_fiyat;

        SET v_gecelik_toplam =
            v_gecelik_toplam + v_gecelik_fiyat;

        SET v_tarih = DATE_ADD(v_tarih, INTERVAL 1 DAY);
    END WHILE;

    SET v_indirim_tutari = ROUND(v_gecelik_toplam * (v_indirim_orani / 100), 2);

    SELECT COALESCE(SUM(kh.adet * eh.birim_fiyat), 0)
    INTO v_hizmet_toplam
    FROM konaklama_hizmetleri kh
    JOIN ek_hizmetler eh ON eh.id = kh.ek_hizmet_id
    WHERE kh.konaklama_id = p_konaklama_id;

    SELECT
        v_gecelik_toplam AS oda_ucreti,
        v_indirim_orani AS indirim_orani,
        v_indirim_tutari AS indirim_tutari,
        v_hizmet_toplam AS ek_hizmet_toplami,
        (v_gecelik_toplam - v_indirim_tutari) + v_hizmet_toplam AS genel_toplam;
END$$

DROP PROCEDURE IF EXISTS sp_aylik_doluluk_gelir_raporu$$

CREATE PROCEDURE sp_aylik_doluluk_gelir_raporu(
    IN p_yil INT,
    IN p_ay INT
)
BEGIN
    DECLARE v_baslangic DATE;
    DECLARE v_bitis DATE;
    DECLARE v_toplam_oda INT DEFAULT 0;
    DECLARE v_dolu_oda_gecesi INT DEFAULT 0;
    DECLARE v_gelir DECIMAL(12,2) DEFAULT 0;

    IF p_ay < 1 OR p_ay > 12 OR p_yil < 2000 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Gecersiz yil veya ay';
    END IF;

    SET v_baslangic = STR_TO_DATE(
        CONCAT(p_yil, '-', LPAD(p_ay, 2, '0'), '-01'),
        '%Y-%m-%d'
    );

    SET v_bitis = DATE_ADD(v_baslangic, INTERVAL 1 MONTH);

    SELECT COUNT(*)
    INTO v_toplam_oda
    FROM odalar;

    SELECT COALESCE(SUM(
        DATEDIFF(
            LEAST(r.cikis_tarihi, v_bitis),
            GREATEST(r.giris_tarihi, v_baslangic)
        )
    ), 0)
    INTO v_dolu_oda_gecesi
    FROM rezervasyonlar r
    WHERE r.durum <> 'IPTAL'
      AND r.giris_tarihi < v_bitis
      AND r.cikis_tarihi > v_baslangic;

    SELECT COALESCE(SUM(o.tutar), 0)
    INTO v_gelir
    FROM odemeler o
    WHERE o.tarih >= v_baslangic
      AND o.tarih < v_bitis;

    SELECT
        p_yil AS yil,
        p_ay AS ay,
        v_toplam_oda AS toplam_oda,
        v_dolu_oda_gecesi AS dolu_oda_gecesi,
        COALESCE(
            ROUND(
                v_dolu_oda_gecesi /
                NULLIF(v_toplam_oda * DAY(LAST_DAY(v_baslangic)), 0) * 100,
                2
            ),
            0
        ) AS doluluk_yuzdesi,
        
        v_gelir AS aylik_gelir;
END$$
DELIMITER ;
