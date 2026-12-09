USE otel_rezervasyon;

INSERT INTO rezervasyonlar
(misafir_id, oda_id, giris_tarihi, cikis_tarihi, kisi_sayisi, durum, indirim_orani)
WITH RECURSIVE sayilar AS (
    SELECT 1 AS n
    UNION ALL
    SELECT n + 1 FROM sayilar WHERE n < 200
)
SELECT
    MOD(n - 1, 50) + 1,
    FLOOR((n - 1) / 10) + 1,
    DATE_ADD('2026-01-01', INTERVAL (MOD(n - 1, 10) * 20) DAY),
    DATE_ADD('2026-01-01', INTERVAL (MOD(n - 1, 10) * 20 + 10) DAY),
    2,
    'ONAYLI',
    0.00
FROM sayilar
ORDER BY n;
