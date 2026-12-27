USE otel_rezervasyon;

-- Test ve sunum icin hazir kullanici hesaplari (BCrypt hash):
--   yonetici   / Yonetici123   (YONETICI)
--   resepsiyon / Resepsiyon123 (RESEPSIYON)
--   misafir1   / Misafir123    (MISAFIR -> id=1 Ahmet Yilmaz)

INSERT IGNORE INTO kullanicilar (kullanici_adi, sifre_hash, rol, misafir_id, personel_id)
SELECT 'yonetici',
       '$2a$10$uci.0np2G9TxJJThQL6YmejTqS6AqNY0zhVO4MbbwqIoPfyGa09.S',
       'YONETICI',
       NULL,
       p.id
FROM personel p
WHERE p.gorev = 'YONETICI'
ORDER BY p.id
LIMIT 1;

INSERT IGNORE INTO kullanicilar (kullanici_adi, sifre_hash, rol, misafir_id, personel_id)
SELECT 'resepsiyon',
       '$2a$10$tUvcIhPKtMBg5UEJeJLL1.bUDSeT7Rh.qvXkkV0vHgqHtNwat4NLW',
       'RESEPSIYON',
       NULL,
       p.id
FROM personel p
WHERE p.gorev = 'RESEPSIYON'
ORDER BY p.id
LIMIT 1;

INSERT IGNORE INTO kullanicilar (kullanici_adi, sifre_hash, rol, misafir_id, personel_id)
SELECT 'misafir1',
       '$2a$10$lTDheW.9DI.AQEIt7URhGeoC2rRojXzJuyqXM5Lc1OF0Uc9zwkxAG',
       'MISAFIR',
       m.id,
       NULL
FROM misafirler m
ORDER BY m.id
LIMIT 1;

SELECT id, kullanici_adi, rol, misafir_id, personel_id FROM kullanicilar;
