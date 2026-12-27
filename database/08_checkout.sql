USE otel_rezervasyon;

DROP PROCEDURE IF EXISTS sp_checkout;

DELIMITER $$

CREATE PROCEDURE sp_checkout(
    IN p_konaklama_id BIGINT,
    IN p_odeme_turu VARCHAR(20),
    IN p_personel_id BIGINT
)
BEGIN
    DECLARE v_rezervasyon_id BIGINT;
    DECLARE v_oda_tipi_id BIGINT;
    DECLARE v_giris DATE;
    DECLARE v_cikis DATE;
    DECLARE v_taban_fiyat DECIMAL(10,2);
    DECLARE v_indirim_orani DECIMAL(5,2) DEFAULT 0;
    DECLARE v_indirim_tutari DECIMAL(10,2) DEFAULT 0;
    DECLARE v_tarih DATE;
    DECLARE v_gecelik_fiyat DECIMAL(10,2);
    DECLARE v_oda_ucreti DECIMAL(10,2) DEFAULT 0;
    DECLARE v_hizmet_toplam DECIMAL(10,2) DEFAULT 0;
    DECLARE v_genel_toplam DECIMAL(10,2) DEFAULT 0;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    IF NOT EXISTS (SELECT 1 FROM konaklamalar WHERE id = p_konaklama_id) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Konaklama kaydi bulunamadi';
    END IF;

    IF EXISTS (SELECT 1 FROM konaklamalar
               WHERE id = p_konaklama_id AND gercek_cikis IS NOT NULL) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Bu konaklama icin check-out zaten yapilmis';
    END IF;

    SELECT r.id, o.oda_tipi_id, r.giris_tarihi, r.cikis_tarihi,
           t.temel_fiyat, COALESCE(r.indirim_orani, 0)
    INTO v_rezervasyon_id, v_oda_tipi_id, v_giris, v_cikis,
         v_taban_fiyat, v_indirim_orani
    FROM konaklamalar k
    JOIN rezervasyonlar r ON r.id = k.rezervasyon_id
    JOIN odalar o ON o.id = r.oda_id
    JOIN oda_tipleri t ON t.id = o.oda_tipi_id
    WHERE k.id = p_konaklama_id
    FOR UPDATE;

    SET v_tarih = v_giris;
    WHILE v_tarih < v_cikis DO
        SELECT COALESCE(
            (SELECT sf.gecelik_fiyat
             FROM sezon_fiyatlari sf
             WHERE sf.oda_tipi_id = v_oda_tipi_id
               AND v_tarih >= sf.baslangic_tarihi
               AND v_tarih <= sf.bitis_tarihi
             ORDER BY sf.baslangic_tarihi DESC
             LIMIT 1),
            v_taban_fiyat
        ) INTO v_gecelik_fiyat;

        SET v_oda_ucreti = v_oda_ucreti + v_gecelik_fiyat;
        SET v_tarih = DATE_ADD(v_tarih, INTERVAL 1 DAY);
    END WHILE;

    SET v_indirim_tutari = ROUND(v_oda_ucreti * (v_indirim_orani / 100), 2);

    SELECT COALESCE(SUM(kh.adet * eh.birim_fiyat), 0)
    INTO v_hizmet_toplam
    FROM konaklama_hizmetleri kh
    JOIN ek_hizmetler eh ON eh.id = kh.ek_hizmet_id
    WHERE kh.konaklama_id = p_konaklama_id;

    SET v_genel_toplam = (v_oda_ucreti - v_indirim_tutari) + v_hizmet_toplam;

    UPDATE konaklamalar
    SET gercek_cikis = NOW(),
        personel_id = COALESCE(p_personel_id, personel_id)
    WHERE id = p_konaklama_id;

    UPDATE rezervasyonlar
    SET durum = 'TAMAMLANDI'
    WHERE id = v_rezervasyon_id;

    INSERT INTO odemeler (konaklama_id, tutar, odeme_turu)
    VALUES (p_konaklama_id, v_genel_toplam, p_odeme_turu);

    COMMIT;

    SELECT p_konaklama_id AS konaklama_id,
           v_oda_ucreti AS oda_ucreti,
           v_indirim_orani AS indirim_orani,
           v_indirim_tutari AS indirim_tutari,
           v_hizmet_toplam AS ek_hizmet_toplami,
           v_genel_toplam AS odenen_tutar,
           p_odeme_turu AS odeme_turu;
END$$

DELIMITER ;
