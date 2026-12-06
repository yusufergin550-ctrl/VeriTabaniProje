USE otel_rezervasyon;

-- 1. Personel tablosu
CREATE TABLE IF NOT EXISTS personel (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ad VARCHAR(50) NOT NULL,
    soyad VARCHAR(50) NOT NULL,
    gorev VARCHAR(30) NOT NULL,
    ise_giris_tarihi DATE NOT NULL,
    CHECK (gorev IN ('RESEPSIYON', 'KAT_GOREVLISI', 'YONETICI'))
);

-- 2. Ek hizmetler tablosu
CREATE TABLE IF NOT EXISTS ek_hizmetler (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    hizmet_adi VARCHAR(100) NOT NULL UNIQUE,
    birim_fiyat DECIMAL(10,2) NOT NULL,
    CHECK (birim_fiyat >= 0)
);

-- 3. Konaklama hizmetleri tablosu
CREATE TABLE IF NOT EXISTS konaklama_hizmetleri (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    konaklama_id BIGINT NOT NULL,
    ek_hizmet_id BIGINT NOT NULL,
    adet INT NOT NULL DEFAULT 1,
    tarih DATE NOT NULL,
    FOREIGN KEY (konaklama_id) REFERENCES konaklamalar(id),
    FOREIGN KEY (ek_hizmet_id) REFERENCES ek_hizmetler(id),
    CHECK (adet > 0)
);

-- 4. Ödemeler tablosu
CREATE TABLE IF NOT EXISTS odemeler (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    konaklama_id BIGINT NOT NULL,
    tutar DECIMAL(10,2) NOT NULL,
    odeme_turu VARCHAR(20) NOT NULL,
    tarih DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (konaklama_id) REFERENCES konaklamalar(id),
    CHECK (tutar > 0),
    CHECK (odeme_turu IN ('NAKIT', 'KART'))
);

-- 5. Kullanıcılar tablosu
CREATE TABLE IF NOT EXISTS kullanicilar (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    kullanici_adi VARCHAR(50) NOT NULL UNIQUE,
    sifre_hash VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL,
    misafir_id BIGINT NULL,
    personel_id BIGINT NULL,
    FOREIGN KEY (misafir_id) REFERENCES misafirler(id),
    FOREIGN KEY (personel_id) REFERENCES personel(id),
    CHECK (rol IN ('MISAFIR', 'RESEPSIYON', 'YONETICI')),
    CHECK (
        (rol = 'MISAFIR' AND misafir_id IS NOT NULL AND personel_id IS NULL)
        OR
        (rol IN ('RESEPSIYON', 'YONETICI') AND personel_id IS NOT NULL AND misafir_id IS NULL)
    )
);

-- 6. Temizlik kayıtları tablosu
CREATE TABLE IF NOT EXISTS temizlik_kayitlari (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    oda_id BIGINT NOT NULL,
    personel_id BIGINT NOT NULL,
    tarih DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    durum VARCHAR(30) NOT NULL,
    FOREIGN KEY (oda_id) REFERENCES odalar(id),
    FOREIGN KEY (personel_id) REFERENCES personel(id),
    CHECK (durum IN ('BEKLIYOR', 'TAMAMLANDI'))
);

-- 7. İşlem geçmişi tablosu
CREATE TABLE IF NOT EXISTS islem_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tablo_adi VARCHAR(50) NOT NULL,
    islem_turu VARCHAR(20) NOT NULL,
    kayit_id BIGINT NOT NULL,
    aciklama TEXT,
    tarih DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);