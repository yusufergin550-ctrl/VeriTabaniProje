USE otel_rezervasyon;

INSERT IGNORE INTO oda_tipleri (ad, aciklama, kapasite, temel_fiyat)
VALUES
('Standart', 'Tek veya çift kişilik standart oda', 2, 1500.00),
('Deluxe', 'Genis ve konforlu oda', 3, 2500.00),
('Suit', 'Oturma alanina sahip suit oda', 4, 4000.00);

INSERT IGNORE INTO odalar (oda_numarasi, kat, durum, oda_tipi_id)
SELECT v.oda_numarasi, v.kat, 'BOS', t.id
FROM (
    SELECT '101' oda_numarasi, 1 kat, 'Standart' tip UNION ALL
    SELECT '102', 1, 'Standart' UNION ALL
    SELECT '103', 1, 'Standart' UNION ALL
    SELECT '104', 1, 'Standart' UNION ALL
    SELECT '105', 1, 'Standart' UNION ALL
    SELECT '201', 2, 'Standart' UNION ALL
    SELECT '202', 2, 'Standart' UNION ALL
    SELECT '203', 2, 'Standart' UNION ALL
    SELECT '204', 2, 'Standart' UNION ALL
    SELECT '205', 2, 'Standart' UNION ALL
    SELECT '301', 3, 'Deluxe' UNION ALL
    SELECT '302', 3, 'Deluxe' UNION ALL
    SELECT '303', 3, 'Deluxe' UNION ALL
    SELECT '304', 3, 'Deluxe' UNION ALL
    SELECT '305', 3, 'Deluxe' UNION ALL
    SELECT '401', 4, 'Deluxe' UNION ALL
    SELECT '402', 4, 'Deluxe' UNION ALL
    SELECT '403', 4, 'Suit' UNION ALL
    SELECT '404', 4, 'Suit' UNION ALL
    SELECT '405', 4, 'Suit'
) v
JOIN oda_tipleri t ON t.ad = v.tip;

INSERT IGNORE INTO misafirler
(ad, soyad, tc_pasaport_no, telefon, email, dogum_tarihi)
VALUES
('Ahmet','Yilmaz','TEST000000000001','05000000001','ahmet.yilmaz@example.com','1995-04-12'),
('Mehmet','Demir','TEST000000000002','05000000002','mehmet.demir@example.com','1992-08-21'),
('Ayse','Kaya','TEST000000000003','05000000003','ayse.kaya@example.com','1998-02-15'),
('Fatma','Celik','TEST000000000004','05000000004','fatma.celik@example.com','1996-11-03'),
('Mustafa','Sahin','TEST000000000005','05000000005','mustafa.sahin@example.com','1990-06-18'),
('Zeynep','Yildiz','TEST000000000006','05000000006','zeynep.yildiz@example.com','2000-01-25'),
('Emre','Aydin','TEST000000000007','05000000007','emre.aydin@example.com','1997-09-14'),
('Elif','Ozdemir','TEST000000000008','05000000008','elif.ozdemir@example.com','1994-03-30'),
('Burak','Arslan','TEST000000000009','05000000009','burak.arslan@example.com','1993-12-07'),
('Merve','Dogan','TEST000000000010','05000000010','merve.dogan@example.com','1999-07-19'),
('Can','Kurt','TEST000000000011','05000000011','can.kurt@example.com','1991-05-10'),
('Deniz','Aksoy','TEST000000000012','05000000012','deniz.aksoy@example.com','1998-10-22'),
('Ece','Polat','TEST000000000013','05000000013','ece.polat@example.com','1997-01-16'),
('Mert','Koc','TEST000000000014','05000000014','mert.koc@example.com','1995-07-08'),
('Selin','Kilic','TEST000000000015','05000000015','selin.kilic@example.com','1999-04-27'),
('Onur','Aslan','TEST000000000016','05000000016','onur.aslan@example.com','1993-02-11'),
('Derya','Yalcin','TEST000000000017','05000000017','derya.yalcin@example.com','1996-09-05'),
('Kerem','Gunes','TEST000000000018','05000000018','kerem.gunes@example.com','1994-12-19'),
('Seda','Tas','TEST000000000019','05000000019','seda.tas@example.com','2000-06-13'),
('Baris','Eren','TEST000000000020','05000000020','baris.eren@example.com','1992-03-24');
