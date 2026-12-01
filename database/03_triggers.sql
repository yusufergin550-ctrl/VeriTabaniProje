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

DELIMITER ;
