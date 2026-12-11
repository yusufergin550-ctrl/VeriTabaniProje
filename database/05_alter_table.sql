USE otel_rezervasyon;

ALTER TABLE misafirler
ADD COLUMN adres VARCHAR(200) NULL;

ALTER TABLE misafirler
ADD COLUMN acil_telefon VARCHAR(20) NULL;

ALTER TABLE oda_tipleri
ADD COLUMN detayli_aciklama VARCHAR(500) NULL;

ALTER TABLE odalar
ADD COLUMN bakim_aciklamasi VARCHAR(300) NULL;

ALTER TABLE rezervasyonlar
ADD COLUMN indirim_orani DECIMAL(5,2) NOT NULL DEFAULT 0.00
CHECK (indirim_orani >= 0 AND indirim_orani <= 100);