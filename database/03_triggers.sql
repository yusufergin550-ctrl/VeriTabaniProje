USE otel_rezervasyon;

DROP TRIGGER IF EXISTS trg_rez_cakisma_insert;
DROP TRIGGER IF EXISTS trg_rez_cakisma_update;

DELIMITER $$

CREATE TRIGGER trg_rez_cakisma_insert
BEFORE INSERT ON rezervasyonlar
FOR EACH ROW
BEGIN
    IF NEW.durum <> 'IPTAL' AND EXISTS (
        SELECT 1 FROM rezervasyonlar
        WHERE oda_id = NEW.oda_id
          AND durum <> 'IPTAL'
          AND NEW.giris_tarihi < cikis_tarihi
          AND NEW.cikis_tarihi > giris_tarihi
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Bu oda secilen tarihlerde zaten rezerve edilmis';
    END IF;
END$$

CREATE TRIGGER trg_rez_cakisma_update
BEFORE UPDATE ON rezervasyonlar
FOR EACH ROW
BEGIN
    IF NEW.durum <> 'IPTAL' AND EXISTS (
        SELECT 1 FROM rezervasyonlar
        WHERE oda_id = NEW.oda_id
          AND id <> NEW.id
          AND durum <> 'IPTAL'
          AND NEW.giris_tarihi < cikis_tarihi
          AND NEW.cikis_tarihi > giris_tarihi
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Bu oda secilen tarihlerde zaten rezerve edilmis';
    END IF;
END$$

DROP TRIGGER IF EXISTS trg_konaklama_checkin$$
DROP TRIGGER IF EXISTS trg_konaklama_checkout$$

CREATE TRIGGER trg_konaklama_checkin
AFTER INSERT ON konaklamalar
FOR EACH ROW
BEGIN
    UPDATE odalar
    SET durum = 'DOLU'
    WHERE id = (
        SELECT oda_id
        FROM rezervasyonlar
        WHERE id = NEW.rezervasyon_id
    );
END$$

CREATE TRIGGER trg_konaklama_checkout
AFTER UPDATE ON konaklamalar
FOR EACH ROW
BEGIN
    IF OLD.gercek_cikis IS NULL AND NEW.gercek_cikis IS NOT NULL THEN
        UPDATE odalar
        SET durum = 'TEMIZLIKTE'
        WHERE id = (
            SELECT oda_id
            FROM rezervasyonlar
            WHERE id = NEW.rezervasyon_id
        );
    END IF;
END$$

DROP TRIGGER IF EXISTS trg_rez_log_insert$$
DROP TRIGGER IF EXISTS trg_rez_log_update$$
DROP TRIGGER IF EXISTS trg_rez_log_delete$$
DROP TRIGGER IF EXISTS trg_odeme_log_insert$$
DROP TRIGGER IF EXISTS trg_odeme_log_update$$
DROP TRIGGER IF EXISTS trg_odeme_log_delete$$

-- Rezervasyon ekleme logu
CREATE TRIGGER trg_rez_log_insert
AFTER INSERT ON rezervasyonlar
FOR EACH ROW
BEGIN
    INSERT INTO islem_log (tablo_adi, islem_turu, kayit_id, aciklama)
    VALUES ('rezervasyonlar', 'INSERT', NEW.id,
            CONCAT('Yeni rezervasyon eklendi. Oda ID: ', NEW.oda_id));
END$$

-- Rezervasyon güncelleme logu
CREATE TRIGGER trg_rez_log_update
AFTER UPDATE ON rezervasyonlar
FOR EACH ROW
BEGIN
    INSERT INTO islem_log (tablo_adi, islem_turu, kayit_id, aciklama)
    VALUES ('rezervasyonlar', 'UPDATE', NEW.id,
            'Rezervasyon bilgileri guncellendi');
END$$

-- Rezervasyon silme logu
CREATE TRIGGER trg_rez_log_delete
AFTER DELETE ON rezervasyonlar
FOR EACH ROW
BEGIN
    INSERT INTO islem_log (tablo_adi, islem_turu, kayit_id, aciklama)
    VALUES ('rezervasyonlar', 'DELETE', OLD.id,
            'Rezervasyon silindi');
END$$

-- Ödeme ekleme logu
CREATE TRIGGER trg_odeme_log_insert
AFTER INSERT ON odemeler
FOR EACH ROW
BEGIN
    INSERT INTO islem_log (tablo_adi, islem_turu, kayit_id, aciklama)
    VALUES ('odemeler', 'INSERT', NEW.id,
            CONCAT('Yeni odeme eklendi. Tutar: ', NEW.tutar));
END$$

-- Ödeme güncelleme logu
CREATE TRIGGER trg_odeme_log_update
AFTER UPDATE ON odemeler
FOR EACH ROW
BEGIN
    INSERT INTO islem_log (tablo_adi, islem_turu, kayit_id, aciklama)
    VALUES ('odemeler', 'UPDATE', NEW.id,
            'Odeme bilgileri guncellendi');
END$$

-- Ödeme silme logu
CREATE TRIGGER trg_odeme_log_delete
AFTER DELETE ON odemeler
FOR EACH ROW
BEGIN
    INSERT INTO islem_log (tablo_adi, islem_turu, kayit_id, aciklama)
    VALUES ('odemeler', 'DELETE', OLD.id,
            'Odeme silindi');
END$$

DELIMITER ;
