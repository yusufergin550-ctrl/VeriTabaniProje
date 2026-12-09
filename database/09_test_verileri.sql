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

INSERT IGNORE INTO misafirler (ad, soyad, tc_pasaport_no, telefon, email, dogum_tarihi) VALUES
('Misafir21','Test','TEST000000000021','05000000021','misafir21@example.com','1995-05-15'),
('Misafir22','Test','TEST000000000022','05000000022','misafir22@example.com','1995-05-15'),
('Misafir23','Test','TEST000000000023','05000000023','misafir23@example.com','1995-05-15'),
('Misafir24','Test','TEST000000000024','05000000024','misafir24@example.com','1995-05-15'),
('Misafir25','Test','TEST000000000025','05000000025','misafir25@example.com','1995-05-15'),
('Misafir26','Test','TEST000000000026','05000000026','misafir26@example.com','1995-05-15'),
('Misafir27','Test','TEST000000000027','05000000027','misafir27@example.com','1995-05-15'),
('Misafir28','Test','TEST000000000028','05000000028','misafir28@example.com','1995-05-15'),
('Misafir29','Test','TEST000000000029','05000000029','misafir29@example.com','1995-05-15'),
('Misafir30','Test','TEST000000000030','05000000030','misafir30@example.com','1995-05-15'),
('Misafir31','Test','TEST000000000031','05000000031','misafir31@example.com','1995-05-15'),
('Misafir32','Test','TEST000000000032','05000000032','misafir32@example.com','1995-05-15'),
('Misafir33','Test','TEST000000000033','05000000033','misafir33@example.com','1995-05-15'),
('Misafir34','Test','TEST000000000034','05000000034','misafir34@example.com','1995-05-15'),
('Misafir35','Test','TEST000000000035','05000000035','misafir35@example.com','1995-05-15'),
('Misafir36','Test','TEST000000000036','05000000036','misafir36@example.com','1995-05-15'),
('Misafir37','Test','TEST000000000037','05000000037','misafir37@example.com','1995-05-15'),
('Misafir38','Test','TEST000000000038','05000000038','misafir38@example.com','1995-05-15'),
('Misafir39','Test','TEST000000000039','05000000039','misafir39@example.com','1995-05-15'),
('Misafir40','Test','TEST000000000040','05000000040','misafir40@example.com','1995-05-15'),
('Misafir41','Test','TEST000000000041','05000000041','misafir41@example.com','1995-05-15'),
('Misafir42','Test','TEST000000000042','05000000042','misafir42@example.com','1995-05-15'),
('Misafir43','Test','TEST000000000043','05000000043','misafir43@example.com','1995-05-15'),
('Misafir44','Test','TEST000000000044','05000000044','misafir44@example.com','1995-05-15'),
('Misafir45','Test','TEST000000000045','05000000045','misafir45@example.com','1995-05-15'),
('Misafir46','Test','TEST000000000046','05000000046','misafir46@example.com','1995-05-15'),
('Misafir47','Test','TEST000000000047','05000000047','misafir47@example.com','1995-05-15'),
('Misafir48','Test','TEST000000000048','05000000048','misafir48@example.com','1995-05-15'),
('Misafir49','Test','TEST000000000049','05000000049','misafir49@example.com','1995-05-15'),
('Misafir50','Test','TEST000000000050','05000000050','misafir50@example.com','1995-05-15');
