# Otel Rezervasyon ve Konaklama Yönetim Sistemi — Proje Raporu

**Ders:** Veritabanı Yönetim Sistemleri  
**Grup Üyeleri:** Yusuf Ergin (455083), Mustafa Üçüncü (451873)  
**Teknolojiler:** MySQL 8, Java 21, Spring Boot 4.2.0, Spring Security (OAuth2 Resource Server / HS256 JWT), Spring Data JPA + JDBC, HTML/CSS/JS  
**ER Diyagramı:** [`docs/er-diyagrami.pdf`](er-diyagrami.pdf)  
**Postman Koleksiyonu:** [`rezervasyon.postman_collection.json`](../rezervasyon.postman_collection.json)

---

## 1. Proje Amacı ve Kapsamı

Bu projede bir otel işletmesinin oda, oda tipi, sezon fiyatı, misafir, rezervasyon, konaklama (check-in/check-out), ek hizmet, ödeme, temizlik ve personel süreçlerini yöneten uçtan uca bir otomasyon sistemi geliştirilmiştir. Projenin temel amacı ilişkisel veritabanı tasarımı, **3NF normalizasyon**, **tarih aralığı çakışma kontrolü**, **TRIGGER**, **STORED PROCEDURE**, **VIEW**, **TRANSACTION (`ROLLBACK`)**, **indeksleme**, katmanlı **REST API**, **JWT tabanlı rol bazlı yetkilendirme** ve **kullanıcı arayüzü** kavramlarını uygulamalı olarak gerçekleştirmektir.

En kritik iş kuralı olan *"aynı odanın çakışan tarihlerde iki kez rezerve edilememesi"* yalnızca uygulama koduna bırakılmamış, doğrudan MySQL trigger seviyesinde zorunlu kılınmıştır. Konaklama toplam tutarı ise her gece için ilgili sezon fiyatı toplanıp `indirim_orani` ve alınan ek hizmetler eklenerek veritabanı prosedürleriyle hesaplanır.

---

## 2. Veritabanı Tasarımı ve 3NF Normalizasyonu

Sistem **13 zorunlu tablodan** oluşmaktadır. Şema ilişkileri [`docs/er-diyagrami.pdf`](er-diyagrami.pdf) dosyasında gösterilmiştir.

| Tablo | Temel Sütunlar | Kısıtlar / İlişkiler |
|---|---|---|
| `oda_tipleri` | `id`, `ad`, `aciklama`, `kapasite`, `temel_fiyat`, `detayli_aciklama` | `PK(id)`, `UNIQUE(ad)` |
| `odalar` | `id`, `oda_numarasi`, `kat`, `durum`, `oda_tipi_id`, `bakim_aciklamasi` | `PK(id)`, `UNIQUE(oda_numarasi)`, `FK(oda_tipi_id)` |
| `sezon_fiyatlari` | `id`, `oda_tipi_id`, `baslangic_tarihi`, `bitis_tarihi`, `gecelik_fiyat` | `FK(oda_tipi_id)`, `CHECK(bitis >= baslangic)`, `CHECK(fiyat > 0)` |
| `misafirler` | `id`, `ad`, `soyad`, `tc_pasaport_no`, `telefon`, `email`, `dogum_tarihi`, `adres`, `acil_telefon` | `UNIQUE(tc_pasaport_no)`, `UNIQUE(email)` |
| `personel` | `id`, `ad`, `soyad`, `gorev`, `ise_giris_tarihi` | `CHECK(gorev IN ('RESEPSIYON','KAT_GOREVLISI','YONETICI'))` |
| `kullanicilar` | `id`, `kullanici_adi`, `sifre_hash`, `rol`, `misafir_id`, `personel_id` | `UNIQUE(kullanici_adi)`, `FK(misafir_id)`, `FK(personel_id)`, rol-FK `CHECK` |
| `rezervasyonlar` | `id`, `misafir_id`, `oda_id`, `giris_tarihi`, `cikis_tarihi`, `kisi_sayisi`, `durum`, `olusturma_tarihi`, `indirim_orani` | `FK(misafir_id, oda_id)`, tarih/kişi/durum/indirim `CHECK` |
| `konaklamalar` | `id`, `rezervasyon_id`, `gercek_giris`, `gercek_cikis`, `personel_id` | `UNIQUE(rezervasyon_id)`, `FK(rezervasyon_id, personel_id)`, zaman `CHECK` |
| `ek_hizmetler` | `id`, `hizmet_adi`, `birim_fiyat` | `UNIQUE(hizmet_adi)`, `CHECK(birim_fiyat >= 0)` |
| `konaklama_hizmetleri` | `id`, `konaklama_id`, `ek_hizmet_id`, `adet`, `tarih` | `FK(konaklama_id, ek_hizmet_id)`, `CHECK(adet > 0)` |
| `odemeler` | `id`, `konaklama_id`, `tutar`, `odeme_turu`, `tarih` | `FK(konaklama_id)`, `CHECK(tutar > 0)`, `CHECK(odeme_turu IN ('NAKIT','KART'))` |
| `temizlik_kayitlari` | `id`, `oda_id`, `personel_id`, `tarih`, `durum` | `FK(oda_id, personel_id)`, `CHECK(durum IN ('BEKLIYOR','TAMAMLANDI'))` |
| `islem_log` | `id`, `tablo_adi`, `islem_turu`, `kayit_id`, `aciklama`, `tarih` | Trigger’lar tarafından doldurulur |

### Normalizasyon Değerlendirmesi
- **1NF (Birinci Normal Form):** Her sütunda yalnızca atomik değer tutulmuştur; tekrarlayan sütun grubu veya virgülle ayrılmış liste yoktur.
- **2NF (İkinci Normal Form):** Tüm tablolarda tek sütunlu birincil anahtar (`id AUTO_INCREMENT`) kullanıldığından bileşik anahtara kısmi bağımlılık bulunmamaktadır.
- **3NF (Üçüncü Normal Form):** Geçişli bağımlılıklar ayrıştırılmıştır:
  - Oda tipinin kapasite, açıklama ve temel fiyat bilgileri `odalar` yerine `oda_tipleri` tablosunda tutulur.
  - Sezona bağlı gecelik fiyat değişimleri `sezon_fiyatlari` tablosuna ayrılmıştır.
  - Ek hizmetin birim fiyatı `konaklama_hizmetleri` yerine `ek_hizmetler` tablosunda saklanır.
  - Kimlik/giriş bilgileri `kullanicilar` tablosunda tutulup `CHECK` kısıtıyla `MISAFIR` → `misafir_id`, `RESEPSIYON`/`YONETICI` → `personel_id` tutarlılığı korunur.

---

## 3. Veritabanı Nesneleri

### 3.1. Trigger’lar (`database/03_triggers.sql`)
1. **Çakışma engelleme (`trg_rez_cakisma_insert`, `trg_rez_cakisma_update`):** `durum <> 'IPTAL'` koşulunda `NEW.giris_tarihi < cikis_tarihi AND NEW.cikis_tarihi > giris_tarihi` örtüşmesi tespit edilirse `SIGNAL SQLSTATE '45000'` fırlatarak işlemi veritabanı seviyesinde reddeder.
2. **Oda durumu güncelleme (`trg_konaklama_checkin`, `trg_konaklama_checkout`):** `konaklamalar` tablosuna kayıt eklendiğinde (check-in) ilgili odayı `DOLU`, `gercek_cikis` `NULL`’dan dolu değere geçtiğinde (check-out) odayı `TEMIZLIKTE` durumuna alır.
3. **İşlem geçmişi (`trg_rez_log_insert/update/delete`, `trg_odeme_log_insert/update/delete`):** `rezervasyonlar` ve `odemeler` üzerindeki tüm `INSERT`, `UPDATE`, `DELETE` hareketlerini `islem_log` tablosuna kaydeder.

### 3.2. Stored Procedure’ler (`database/04_procedures.sql`, `database/08_checkout.sql`)
1. **`sp_bos_odalar(p_giris, p_cikis, p_oda_tipi_id)`:** Tarih geçerliliğini denetler, `BAKIMDA` olmayan ve seçilen tarih aralığında çakışan aktif rezervasyonu bulunmayan odaları listeler.
2. **`sp_konaklama_toplam_hesapla(p_konaklama_id)`:** Konaklanan her gece için `sezon_fiyatlari` (`baslangic_tarihi <= tarih <= bitis_tarihi`), yoksa `temel_fiyat` kullanarak oda ücretini toplar; `rezervasyonlar.indirim_orani` indirimini uygular ve `konaklama_hizmetleri` toplamını ekleyerek `genel_toplam` döndürür.
3. **`sp_aylik_doluluk_gelir_raporu(p_yil, p_ay)`:** İlgili aydaki toplam oda sayısı, dolu oda gecesi, doluluk yüzdesi ve `odemeler` üzerinden aylık toplam geliri üretir.
4. **`sp_checkout(p_konaklama_id, p_odeme_turu, p_personel_id)`:** Check-out işlemini atomik `TRANSACTION` olarak gerçekleştirir.

### 3.3. Transaction ve `ROLLBACK` (`sp_checkout`)
`sp_checkout` prosedürü `START TRANSACTION` ile başlar ve `DECLARE EXIT HANDLER FOR SQLEXCEPTION` içinde `ROLLBACK; RESIGNAL;` tanımlar. Tek işlem içinde:
1. Konaklama kaydı `FOR UPDATE` ile kilitlenir ve zaten check-out yapılmadığı doğrulanır.
2. Sezon fiyatı + indirim + ek hizmet toplamı hesaplanır.
3. `konaklamalar.gercek_cikis` güncellenir (bu adım `trg_konaklama_checkout` ile odayı `TEMIZLIKTE` yapar).
4. `rezervasyonlar.durum = 'TAMAMLANDI'` yapılır.
5. `odemeler` tablosuna ödeme kaydı eklenir (`CHECK (odeme_turu IN ('NAKIT','KART'))`).

Adımlardan herhangi biri başarısız olursa (ör. geçersiz `odeme_turu`), `ROLLBACK` çalışır; konaklama, rezervasyon durumu, ödeme ve oda durumu değişikliklerinin **tamamı** geri alınır.

### 3.4. View’lar (`database/07_views.sql`)
1. **`vw_bugun_giris_cikis`:** `CURDATE()` itibarıyla bugün giriş (`BEKLEMEDE`/`ONAYLI`) ve çıkış (`durum <> 'IPTAL'`) yapacak misafirleri `UNION ALL` ile birleştirir.
2. **`vw_oda_durum`:** Her odanın güncel durumunu ve `TAMAMLANDI` durumundaki en son temizlik tarihini (`MAX(tk.tarih)`) `LEFT JOIN` + `GROUP BY` ile listeler.

### 3.5. Örnek Veri
- `09_test_verileri.sql`: 3 oda tipi (`Standart`, `Deluxe`, `Suit`), **20 oda**, **50 misafir**
- `10_rezervasyon_test_verileri.sql`: Recursive CTE ile **200 rezervasyon**
- `12_ek_veriler.sql`: 5 personel, 5 ek hizmet, 2026–2027 sezon fiyatları, örnek konaklamalar, konaklama hizmetleri, ödemeler ve temizlik kayıtları
- `15_kullanici_seed.sql`: `yonetici`, `resepsiyon` ve `misafir1` için BCrypt hash’li test hesapları

---

## 4. Backend Mimarisi, API ve Güvenlik

### 4.1. Katmanlı Mimari
Backend Spring Boot 4.2.0 (Java 21) ile geliştirilmiş ve sorumluluklar şu paketlere ayrılmıştır:
- `entity` (13 JPA entity — `ddl-auto=validate` ile MySQL şeması doğrulanır)
- `repository` (13 JPA repository + `JdbcTemplate` kullanan `VeritabaniNesneRepository`)
- `dto` (15 validasyonlu `record`/sınıf DTO)
- `service` (15 iş mantığı servisi)
- `controller` (14 REST controller)
- `security` (`SecurityConfig`, `JwtConfig`, `JwtService`, `PasswordConfig`)
- `exception` (`CakismaException`, `GlobalExceptionHandler`)

### 4.2. Stored Procedure ve View’ların API Üzerinden Çağrılması
| Veritabanı Nesnesi | API Uç Noktası |
|---|---|
| `sp_bos_odalar` | `GET /api/odalar/bos?giris=...&cikis=...&odaTipiId=...` |
| `sp_konaklama_toplam_hesapla` | `GET /api/konaklamalar/{id}/toplam` |
| `sp_checkout` (`TRANSACTION`) | `POST /api/konaklamalar/{id}/checkout` |
| `sp_aylik_doluluk_gelir_raporu` | `GET /api/raporlar/aylik?yil=...&ay=...` |
| `vw_bugun_giris_cikis` | `GET /api/raporlar/bugun-giris-cikis` |
| `vw_oda_durum` | `GET /api/raporlar/oda-durum` |

### 4.3. JWT Kimlik Doğrulama ve Rol Bazlı Yetkilendirme
- **JWT Doğrulama Filtresi:** Spring Security OAuth2 Resource Server’ın **`BearerTokenAuthenticationFilter`** filtresi (`SecurityConfig` → `.oauth2ResourceServer(oauth2 -> oauth2.jwt(...))`) her korumalı istekte `Authorization: Bearer <token>` başlığını yakalayıp doğrular. İmza (`HS256`), geçerlilik süresi (`exp`, 1 saat) ve `issuer = "otel-rezervasyon"` kontrolü `JwtConfig` içindeki `NimbusJwtDecoder` tarafından yapılır.
- **Rol Bilgisinin Token’daki Yeri:** Rol bilgisi JWT payload’ındaki **`rol`** claim’inde saklanır (`JwtService.tokenOlustur` → `.claim("rol", rol)`). `jwtAuthenticationConverter` bu değeri `ROLE_MISAFIR`, `ROLE_RESEPSIYON` veya `ROLE_YONETICI` authority’sine dönüştürür.
- **Şifre Güvenliği:** Şifreler `BCryptPasswordEncoder` ile hashlenerek `kullanicilar.sifre_hash` sütununda saklanır.
- **Yetkilendirme Özeti:**
  - Herkese açık: `POST /api/auth/login`, `POST /api/auth/register`
  - `MISAFIR`: Boş oda arama, katalog okuma ve kendi kayıtları (`/api/rezervasyonlar/benim`, `/{id}/benim-iptal`, `/api/konaklamalar/benim`)
  - `RESEPSIYON` + `YONETICI`: Misafirler, rezervasyonlar, check-in/check-out, ek hizmet ekleme, ödemeler, temizlik kayıtları ve 2 view raporu
  - `YONETICI`: Oda, oda tipi, sezon fiyatı, ek hizmet, personel CRUD, aylık doluluk/gelir raporu (`sp_aylik_doluluk_gelir_raporu`) ve `islem_log`
  - Tanımsız tüm yollar `.anyRequest().denyAll()` ile reddedilir (`403`).

---

## 5. Frontend Ekranları

`frontend/` altındaki web arayüzü doğrudan REST API’ye bağlanır:
- **Giriş / Kayıt:** JWT giriş ve misafir kayıt ekranları.
- **Misafir Ekranları:** Tarih ve oda tipine göre boş oda arama (`sp_bos_odalar`), rezervasyon yapma, kendi rezervasyonlarını iptal etme, geçmiş konaklamalar.
- **Resepsiyon Ekranları:** Günlük giriş/çıkış ve oda durum özeti (`vw_bugun_giris_cikis`, `vw_oda_durum`), misafir CRUD, rezervasyon oluşturma/onay/iptal, check-in, ek hizmet ekleme, toplam tutar hesaplama, check-out (`NAKIT`/`KART` ve `GECERSIZ` `ROLLBACK` testi), ödemeler ve temizlik kayıtları.
- **Yönetici Ekranları:** Oda, oda tipi, sezon fiyatı, ek hizmet ve personel CRUD; filtrelenebilir `islem_log` tablosu; **12 aylık doluluk (%) ve gelir (₺) SVG bar grafikleriyle rapor ekranı (ek puan özelliği)**.

---

## 6. İndeksleme ve Performans Karşılaştırması

### Tanımlanan İndeksler
- `rezervasyonlar`: `idx_rez_oda_tarih (oda_id, giris_tarihi, cikis_tarihi)`, `idx_rez_misafir (misafir_id)`, `idx_rez_tarih (giris_tarihi, cikis_tarihi)`
- `sezon_fiyatlari`: `idx_sezon_tip_tarih (oda_tipi_id, baslangic_tarihi, bitis_tarihi)`
- Otomatik `UNIQUE` indeksler: `odalar.oda_numarasi`, `misafirler.email`, `misafirler.tc_pasaport_no`

### 6.1. 200 Satırlık `rezervasyonlar` Testi (`database/11_indeks_performans.sql`)

| Sorgu | İndekssiz (`actual time`, ms) | İndeksli (`actual time`, ms) | Plan |
|---|---|---|---|
| Oda + tarih çakışma sorgusu | `EXPLAIN_ANALYZE_DEGERI` | `EXPLAIN_ANALYZE_DEGERI` | Table scan vs Index range scan |

**200 rezervasyonda fark neden küçüktür?**  
200 satırlık tablo MySQL InnoDB’de yalnızca bir veya birkaç 16 KB veri sayfasına sığar ve tamamı bellekte (buffer pool) tutulur. Bu ölçekte tüm tabloyu taramak (full table scan) da çok düşük maliyetle milisaniyenin altında tamamlanır. İndeksin gerçek etkisi binlerce/yüz binlerce satırlık veri hacimlerinde belirginleşir.

### 6.2. 100.000 Satırlık `rez_perf_test` Testi (`database/13_indeks_buyuk_test.sql`)

| Sorgu | İndekssiz (`actual time`, ms) | İndeksli (`actual time`, ms) | Fark / Hızlanma |
|---|---|---|---|
| Oda + tarih çakışma (`COUNT(*)`) | `EXPLAIN_ANALYZE_DEGERI` | `EXPLAIN_ANALYZE_DEGERI` | `HIZLANMA` |
| `misafir_email` araması | `EXPLAIN_ANALYZE_DEGERI` | `EXPLAIN_ANALYZE_DEGERI` | `HIZLANMA` |

*(MySQL Workbench’te `11_indeks_performans.sql` ve `13_indeks_buyuk_test.sql` çalıştırılıp elde edilen `EXPLAIN ANALYZE` değerleri ve ekran görüntüleri teslim öncesinde bu tablolara işlenir.)*

---

## 7. Test Senaryoları ve Doğrulama Sonuçları

Otomatik testler (`./mvnw test`): **24 çalıştırıldı, 0 hata, 0 başarısızlık (24/24 geçti).**  
Postman koleksiyonu: [`rezervasyon.postman_collection.json`](../rezervasyon.postman_collection.json) (7 grup, 42 istek).

| # | Test Senaryosu | Beklenen | Gerçekleşen Sonuç |
|---|---|---|---|
| 1 | `POST /api/auth/login` (`yonetici`, `misafir1`) | 200 OK, HS256 JWT döner | **Geçti** (JWT alındı ve doğrulandı) |
| 2 | Tokensiz `GET /api/rezervasyonlar` | 401 Unauthorized | **Geçti** (`SecurityAccessTest`) |
| 3 | `MISAFIR` → `GET /api/rezervasyonlar` | 403 Forbidden | **Geçti** (canlı `curl`: HTTP 403) |
| 4 | `MISAFIR` → `GET /api/rezervasyonlar/benim` | 200 OK (yalnız kendi kayıtları) | **Geçti** (canlı `curl`: HTTP 200) |
| 5 | `GET /api/odalar/bos` (`sp_bos_odalar`) | 200 OK, müsait odalar | **Geçti** (`101`, `102`, `103`, ... döndü) |
| 6 | `GET /api/raporlar/bugun-giris-cikis` (`VIEW`) | 200 OK | **Geçti** (`[]`, bugün kayıt yok) |
| 7 | `GET /api/raporlar/oda-durum` (`VIEW`) | 200 OK, durum + son temizlik | **Geçti** (odalar ve `son_temizlik_tarihi` döndü) |
| 8 | Çakışan rezervasyon (`trg_rez_cakisma_insert`) | 409 Conflict, kayıt eklenmez | **Geçti** (HTTP 409: *"Bu oda secilen tarihlerde zaten rezerve edilmis"*) |
| 9 | `GET /api/raporlar/aylik?yil=2026&ay=1` (`SP`) | 200 OK, doluluk ve gelir | **Geçti** (`toplam_oda: 20`, `dolu_oda_gecesi: 400`, `doluluk_yuzdesi: 64.52`, `aylik_gelir: 168100.00`) |
| 10 | Check-in (`POST /api/konaklamalar/checkin`) | 201 Created, oda `DOLU` olur | Frontend/Postman doğrulaması eklenecek |
| 11 | Hatalı ödeme türü ile check-out (`sp_checkout`) | Hata + `ROLLBACK` | Frontend/Postman doğrulaması eklenecek |
| 12 | Geçerli check-out (`sp_checkout`) + `islem_log` | 200 OK, ödeme oluşur, oda `TEMIZLIKTE` | Frontend/Postman doğrulaması eklenecek |

---

## 8. Kurulum Özeti

1. MySQL 8’de `otel_rezervasyon` veritabanında `database/` betiklerini `README.md`’deki sırayla çalıştırın.
2. `DB_PASSWORD` ve `JWT_SECRET` ortam değişkenlerini tanımlayıp `./mvnw test` ve `./mvnw spring-boot:run` çalıştırın.
3. `frontend/index.html` dosyasını tarayıcıda açarak `yonetici`, `resepsiyon` veya `misafir1` hesaplarıyla sistemi test edin.
