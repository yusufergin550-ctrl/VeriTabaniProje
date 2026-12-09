USE otel_rezervasyon;

-- INDEKSLI SORGU
EXPLAIN ANALYZE
SELECT id, oda_id, giris_tarihi, cikis_tarihi
FROM rezervasyonlar FORCE INDEX (idx_rez_oda_tarih)
WHERE oda_id = 1
  AND giris_tarihi < '2026-01-11'
  AND cikis_tarihi > '2026-01-01';

-- INDEKSSIZ SORGU
EXPLAIN ANALYZE
SELECT id, oda_id, giris_tarihi, cikis_tarihi
FROM rezervasyonlar IGNORE INDEX (idx_rez_oda_tarih, idx_rez_tarih, idx_rez_misafir)
WHERE oda_id = 1
  AND giris_tarihi < '2026-01-11'
  AND cikis_tarihi > '2026-01-01';

-- GEREKLI INDEKSLERIN KONTROLU
SHOW INDEX FROM rezervasyonlar;
SHOW INDEX FROM odalar;
SHOW INDEX FROM misafirler;
