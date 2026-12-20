USE otel_rezervasyon;

SET SESSION cte_max_recursion_depth = 200000;

DROP TABLE IF EXISTS rez_perf_test;

CREATE TABLE rez_perf_test (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    misafir_id BIGINT NOT NULL,
    oda_id BIGINT NOT NULL,
    giris_tarihi DATE NOT NULL,
    cikis_tarihi DATE NOT NULL,
    misafir_email VARCHAR(100) NOT NULL
);

INSERT INTO rez_perf_test (misafir_id, oda_id, giris_tarihi, cikis_tarihi, misafir_email)
WITH RECURSIVE sayilar AS (
    SELECT 1 AS n
    UNION ALL
    SELECT n + 1 FROM sayilar WHERE n < 100000
)
SELECT MOD(n, 5000) + 1,
       MOD(n, 20) + 1,
       DATE_ADD('2020-01-01', INTERVAL MOD(n, 2000) DAY),
       DATE_ADD('2020-01-01', INTERVAL MOD(n, 2000) + MOD(n, 7) + 1 DAY),
       CONCAT('kullanici', MOD(n, 5000) + 1, '@example.com')
FROM sayilar;

SELECT COUNT(*) AS satir_sayisi FROM rez_perf_test;

-- INDEKSSIZ (sadece birincil anahtar var)
EXPLAIN ANALYZE
SELECT COUNT(*) FROM rez_perf_test
WHERE oda_id = 7
  AND giris_tarihi < '2023-06-10'
  AND cikis_tarihi > '2023-06-01';

EXPLAIN ANALYZE
SELECT * FROM rez_perf_test
WHERE misafir_email = 'kullanici1234@example.com';

-- INDEKSLERI EKLE
CREATE INDEX idx_perf_oda_tarih ON rez_perf_test (oda_id, giris_tarihi, cikis_tarihi);
CREATE INDEX idx_perf_email ON rez_perf_test (misafir_email);

-- INDEKSLI
EXPLAIN ANALYZE
SELECT COUNT(*) FROM rez_perf_test
WHERE oda_id = 7
  AND giris_tarihi < '2023-06-10'
  AND cikis_tarihi > '2023-06-01';

EXPLAIN ANALYZE
SELECT * FROM rez_perf_test
WHERE misafir_email = 'kullanici1234@example.com';

-- Isin bitince test tablosunu silmek icin:
-- DROP TABLE rez_perf_test;
