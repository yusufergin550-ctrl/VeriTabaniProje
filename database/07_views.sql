USE otel_rezervasyon;

CREATE OR REPLACE VIEW vw_bugun_giris_cikis AS
SELECT 'GIRIS' AS islem, r.id AS rezervasyon_id, m.ad, m.soyad,
       o.oda_numarasi, r.giris_tarihi, r.cikis_tarihi, r.durum
FROM rezervasyonlar r
JOIN misafirler m ON m.id = r.misafir_id
JOIN odalar o ON o.id = r.oda_id
WHERE r.giris_tarihi = CURDATE()
  AND r.durum IN ('BEKLEMEDE', 'ONAYLI')
UNION ALL
SELECT 'CIKIS' AS islem, r.id AS rezervasyon_id, m.ad, m.soyad,
       o.oda_numarasi, r.giris_tarihi, r.cikis_tarihi, r.durum
FROM rezervasyonlar r
JOIN misafirler m ON m.id = r.misafir_id
JOIN odalar o ON o.id = r.oda_id
WHERE r.cikis_tarihi = CURDATE()
  AND r.durum <> 'IPTAL';

CREATE OR REPLACE VIEW vw_oda_durum AS
SELECT o.id AS oda_id, o.oda_numarasi, o.kat, t.ad AS oda_tipi, o.durum,
       MAX(tk.tarih) AS son_temizlik_tarihi
FROM odalar o
JOIN oda_tipleri t ON t.id = o.oda_tipi_id
LEFT JOIN temizlik_kayitlari tk
       ON tk.oda_id = o.id AND tk.durum = 'TAMAMLANDI'
GROUP BY o.id, o.oda_numarasi, o.kat, t.ad, o.durum;
