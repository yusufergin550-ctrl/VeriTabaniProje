USE otel_rezervasyon;

-- A1: Misafirlere adres bilgisi ekleme
ALTER TABLE misafirler
ADD COLUMN adres VARCHAR(200) NULL;

-- A2: Misafirlere acil durum telefonu ekleme
ALTER TABLE misafirler
ADD COLUMN acil_telefon VARCHAR(20) NULL;

-- A3: Oda tiplerine ek açıklama alanı ekleme
ALTER TABLE oda_tipleri
ADD COLUMN detayli_aciklama VARCHAR(500) NULL;

-- A5: Odalara bakım açıklaması ekleme
ALTER TABLE odalar
ADD COLUMN bakim_aciklamasi VARCHAR(300) NULL;

-- A6: Rezervasyonlara indirim oranı ekleme
ALTER TABLE rezervasyonlar
ADD COLUMN indirim_orani DECIMAL(5,2) NOT NULL DEFAULT 0.00
CHECK (indirim_orani >= 0 AND indirim_orani <= 100);