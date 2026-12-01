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

DELIMITER ;
