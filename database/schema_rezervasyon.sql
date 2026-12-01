USE otel_rezervasyon;

CREATE TABLE IF NOT EXISTS misafirler (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ad VARCHAR(50) NOT NULL,
    soyad VARCHAR(50) NOT NULL,
    tc_pasaport_no VARCHAR(20) NOT NULL UNIQUE,
    telefon VARCHAR(20),
    email VARCHAR(100) NOT NULL UNIQUE,
    dogum_tarihi DATE
);

CREATE TABLE IF NOT EXISTS sezon_fiyatlari (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    oda_tipi_id BIGINT NOT NULL,
    baslangic_tarihi DATE NOT NULL,
    bitis_tarihi DATE NOT NULL,
    gecelik_fiyat DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_sezon_oda_tipi
        FOREIGN KEY (oda_tipi_id) REFERENCES oda_tipleri(id),
    CONSTRAINT chk_sezon_tarih CHECK (bitis_tarihi >= baslangic_tarihi),
    CONSTRAINT chk_sezon_fiyat CHECK (gecelik_fiyat > 0)
);

CREATE TABLE IF NOT EXISTS rezervasyonlar (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    misafir_id BIGINT NOT NULL,
    oda_id BIGINT NOT NULL,
    giris_tarihi DATE NOT NULL,
    cikis_tarihi DATE NOT NULL,
    kisi_sayisi INT NOT NULL,
    durum VARCHAR(20) NOT NULL DEFAULT 'BEKLEMEDE',
    olusturma_tarihi DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_rez_misafir
        FOREIGN KEY (misafir_id) REFERENCES misafirler(id),
    CONSTRAINT fk_rez_oda
        FOREIGN KEY (oda_id) REFERENCES odalar(id),
    CONSTRAINT chk_rez_tarih CHECK (cikis_tarihi > giris_tarihi),
    CONSTRAINT chk_rez_kisi CHECK (kisi_sayisi > 0),
    CONSTRAINT chk_rez_durum
        CHECK (durum IN ('BEKLEMEDE', 'ONAYLI', 'IPTAL', 'TAMAMLANDI'))
);

-- personel_id icin FK, personeller tablosu eklenince yazilacak
CREATE TABLE IF NOT EXISTS konaklamalar (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    rezervasyon_id BIGINT NOT NULL UNIQUE,
    gercek_giris DATETIME NOT NULL,
    gercek_cikis DATETIME NULL,
    personel_id BIGINT NULL,

    CONSTRAINT fk_konaklama_rezervasyon
        FOREIGN KEY (rezervasyon_id) REFERENCES rezervasyonlar(id),
    CONSTRAINT chk_konaklama_zaman
        CHECK (gercek_cikis IS NULL OR gercek_cikis >= gercek_giris)
);

CREATE INDEX idx_rez_oda_tarih ON rezervasyonlar (oda_id, giris_tarihi, cikis_tarihi);
CREATE INDEX idx_rez_misafir ON rezervasyonlar (misafir_id);
CREATE INDEX idx_rez_tarih ON rezervasyonlar (giris_tarihi, cikis_tarihi);
CREATE INDEX idx_sezon_tip_tarih ON sezon_fiyatlari (oda_tipi_id, baslangic_tarihi, bitis_tarihi);
