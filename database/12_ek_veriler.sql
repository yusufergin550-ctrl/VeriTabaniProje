USE otel_rezervasyon;

SET SQL_SAFE_UPDATES = 0;

INSERT INTO personel (ad, soyad, gorev, ise_giris_tarihi)
SELECT v.ad, v.soyad, v.gorev, v.ise_giris_tarihi
FROM (
    SELECT 'Ayhan' ad, 'Kara' soyad, 'YONETICI' gorev, '2020-03-01' ise_giris_tarihi UNION ALL
    SELECT 'Gamze', 'Bulut', 'RESEPSIYON', '2021-06-15' UNION ALL
    SELECT 'Tolga', 'Yavuz', 'RESEPSIYON', '2022-02-01' UNION ALL
    SELECT 'Hulya', 'Cetin', 'KAT_GOREVLISI', '2021-09-10' UNION ALL
    SELECT 'Recep', 'Basar', 'KAT_GOREVLISI', '2023-04-03'
) v
WHERE NOT EXISTS (SELECT 1 FROM personel);

INSERT IGNORE INTO ek_hizmetler (hizmet_adi, birim_fiyat) VALUES
('Kahvalti', 250.00),
('Spa', 800.00),
('Otopark', 150.00),
('Oda Servisi', 300.00),
('Camasir', 200.00);

INSERT INTO sezon_fiyatlari (oda_tipi_id, baslangic_tarihi, bitis_tarihi, gecelik_fiyat)
SELECT t.id, s.baslangic, s.bitis, ROUND(t.temel_fiyat * s.carpan, 2)
FROM oda_tipleri t
CROSS JOIN (
    SELECT '2026-01-01' baslangic, '2026-03-31' bitis, 0.80 carpan UNION ALL
    SELECT '2026-04-01', '2026-05-31', 1.00 UNION ALL
    SELECT '2026-06-01', '2026-09-30', 1.40 UNION ALL
    SELECT '2026-10-01', '2026-12-31', 1.00 UNION ALL
    SELECT '2027-01-01', '2027-03-31', 0.80 UNION ALL
    SELECT '2027-04-01', '2027-05-31', 1.00 UNION ALL
    SELECT '2027-06-01', '2027-09-30', 1.40 UNION ALL
    SELECT '2027-10-01', '2027-12-31', 1.00
) s
WHERE NOT EXISTS (SELECT 1 FROM sezon_fiyatlari);

INSERT INTO konaklamalar (rezervasyon_id, gercek_giris, gercek_cikis, personel_id)
SELECT r.id,
       CAST(CONCAT(r.giris_tarihi, ' 14:00:00') AS DATETIME),
       CAST(CONCAT(r.cikis_tarihi, ' 11:00:00') AS DATETIME),
       (SELECT MIN(id) FROM personel WHERE gorev = 'RESEPSIYON')
FROM rezervasyonlar r
WHERE MOD(r.id, 4) = 0
  AND r.cikis_tarihi <= '2026-12-01'
  AND NOT EXISTS (SELECT 1 FROM konaklamalar k WHERE k.rezervasyon_id = r.id);

INSERT INTO konaklama_hizmetleri (konaklama_id, ek_hizmet_id, adet, tarih)
SELECT k.id, e.id, 2, DATE(k.gercek_giris)
FROM konaklamalar k
JOIN ek_hizmetler e ON e.hizmet_adi = 'Kahvalti'
WHERE MOD(k.id, 2) = 0
  AND NOT EXISTS (SELECT 1 FROM konaklama_hizmetleri h
                  WHERE h.konaklama_id = k.id AND h.ek_hizmet_id = e.id);

INSERT INTO konaklama_hizmetleri (konaklama_id, ek_hizmet_id, adet, tarih)
SELECT k.id, e.id, 1, DATE(k.gercek_giris)
FROM konaklamalar k
JOIN ek_hizmetler e ON e.hizmet_adi = 'Spa'
WHERE MOD(k.id, 5) = 0
  AND NOT EXISTS (SELECT 1 FROM konaklama_hizmetleri h
                  WHERE h.konaklama_id = k.id AND h.ek_hizmet_id = e.id);

INSERT INTO odemeler (konaklama_id, tutar, odeme_turu, tarih)
WITH RECURSIVE geceler AS (
    SELECT k.id AS konaklama_id, r.giris_tarihi AS gece, r.cikis_tarihi AS cikis,
           o.oda_tipi_id, t.temel_fiyat
    FROM konaklamalar k
    JOIN rezervasyonlar r ON r.id = k.rezervasyon_id
    JOIN odalar o ON o.id = r.oda_id
    JOIN oda_tipleri t ON t.id = o.oda_tipi_id
    WHERE k.gercek_cikis IS NOT NULL
      AND NOT EXISTS (SELECT 1 FROM odemeler p WHERE p.konaklama_id = k.id)
    UNION ALL
    SELECT konaklama_id, DATE_ADD(gece, INTERVAL 1 DAY), cikis, oda_tipi_id, temel_fiyat
    FROM geceler
    WHERE DATE_ADD(gece, INTERVAL 1 DAY) < cikis
),
oda_toplam AS (
    SELECT g.konaklama_id, MAX(g.cikis) AS cikis,
           SUM(COALESCE(
               (SELECT sf.gecelik_fiyat FROM sezon_fiyatlari sf
                WHERE sf.oda_tipi_id = g.oda_tipi_id
                  AND g.gece BETWEEN sf.baslangic_tarihi AND sf.bitis_tarihi
                ORDER BY sf.baslangic_tarihi DESC LIMIT 1),
               g.temel_fiyat)) AS oda_ucreti
    FROM geceler g
    GROUP BY g.konaklama_id
)
SELECT ot.konaklama_id,
       ot.oda_ucreti + COALESCE(
           (SELECT SUM(kh.adet * eh.birim_fiyat)
            FROM konaklama_hizmetleri kh
            JOIN ek_hizmetler eh ON eh.id = kh.ek_hizmet_id
            WHERE kh.konaklama_id = ot.konaklama_id), 0),
       CASE WHEN MOD(ot.konaklama_id, 2) = 0 THEN 'NAKIT' ELSE 'KART' END,
       CAST(CONCAT(ot.cikis, ' 11:00:00') AS DATETIME)
FROM oda_toplam ot;

UPDATE rezervasyonlar
SET durum = 'TAMAMLANDI'
WHERE durum = 'ONAYLI'
  AND id IN (SELECT rezervasyon_id FROM konaklamalar);

INSERT INTO temizlik_kayitlari (oda_id, personel_id, tarih, durum)
SELECT o.id,
       (SELECT MIN(id) FROM personel WHERE gorev = 'KAT_GOREVLISI'),
       NOW() - INTERVAL 1 DAY,
       'TAMAMLANDI'
FROM odalar o
WHERE NOT EXISTS (SELECT 1 FROM temizlik_kayitlari t WHERE t.oda_id = o.id);

UPDATE odalar SET durum = 'BOS';
UPDATE odalar SET durum = 'TEMIZLIKTE' WHERE oda_numarasi = '104';
UPDATE odalar SET durum = 'BAKIMDA', bakim_aciklamasi = 'Klima bakimi' WHERE oda_numarasi = '205';

SET SQL_SAFE_UPDATES = 1;

SELECT 'personel' AS tablo, COUNT(*) AS satir FROM personel
UNION ALL SELECT 'ek_hizmetler', COUNT(*) FROM ek_hizmetler
UNION ALL SELECT 'sezon_fiyatlari', COUNT(*) FROM sezon_fiyatlari
UNION ALL SELECT 'konaklamalar', COUNT(*) FROM konaklamalar
UNION ALL SELECT 'konaklama_hizmetleri', COUNT(*) FROM konaklama_hizmetleri
UNION ALL SELECT 'odemeler', COUNT(*) FROM odemeler
UNION ALL SELECT 'temizlik_kayitlari', COUNT(*) FROM temizlik_kayitlari;
