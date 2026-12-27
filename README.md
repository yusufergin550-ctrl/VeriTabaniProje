# Otel Rezervasyon ve Konaklama Yönetim Sistemi

Veritabanı Yönetim Sistemleri dersi kapsamında geliştirilen; **MySQL 8**, **Spring Boot 4.2.0 (Java 21)**, **HS256 JWT + rol bazlı yetkilendirme** ve **web arayüzü** içeren tam kapsamlı otel otomasyon sistemi.

**Geliştiriciler:** Yusuf Ergin (455083), Mustafa Üçüncü (451873)  
**Mimari:** Katmanlı mimari (`Entity`, `Repository`, `DTO`, `Service`, `Controller`, `Security`, `Exception`)

---

## Özellikler ve Karşılanan Gereksinimler

### 1. Veritabanı (MySQL 8 — 3NF, 13 Tablo)
- **Tablolar:** `oda_tipleri`, `odalar`, `sezon_fiyatlari`, `misafirler`, `personel`, `kullanicilar`, `rezervasyonlar`, `konaklamalar`, `ek_hizmetler`, `konaklama_hizmetleri`, `odemeler`, `temizlik_kayitlari`, `islem_log`
- **ER Diyagramı:** [`docs/er-diyagrami.pdf`](docs/er-diyagrami.pdf)
- **Trigger’lar (`database/03_triggers.sql`):**
  - `trg_rez_cakisma_insert` / `trg_rez_cakisma_update`: Aynı oda için çakışan tarihli rezervasyonları veritabanı seviyesinde `SIGNAL SQLSTATE '45000'` ile engeller.
  - `trg_konaklama_checkin` / `trg_konaklama_checkout`: Check-in’de oda durumunu `DOLU`, check-out’ta `TEMIZLIKTE` yapar.
  - `trg_rez_log_insert/update/delete` ve `trg_odeme_log_insert/update/delete`: Rezervasyon ve ödeme değişikliklerini `islem_log` tablosuna kaydeder.
- **Stored Procedure & Transaction (`database/04_procedures.sql`, `database/08_checkout.sql`):**
  - `sp_bos_odalar(p_giris, p_cikis, p_oda_tipi_id)`
  - `sp_konaklama_toplam_hesapla(p_konaklama_id)` *(sezon fiyatı + `indirim_orani` + ek hizmetler)*
  - `sp_aylik_doluluk_gelir_raporu(p_yil, p_ay)`
  - `sp_checkout(p_konaklama_id, p_odeme_turu, p_personel_id)` *(tek `TRANSACTION`; hata halinde `ROLLBACK` + `RESIGNAL`)*
- **View’lar (`database/07_views.sql`):**
  - `vw_bugun_giris_cikis`
  - `vw_oda_durum`
- **İndeksleme:** `idx_rez_oda_tarih`, `idx_rez_misafir`, `idx_rez_tarih`, `idx_sezon_tip_tarih` ve `UNIQUE` kısıtlarından oluşan indeksler (`odalar.oda_numarasi`, `misafirler.email`, `misafirler.tc_pasaport_no`). Performans testleri: `11_indeks_performans.sql` (200 satır) ve `13_indeks_buyuk_test.sql` (100.000 satır).
- **Örnek Veri:** 20 oda, 50 misafir, 200 rezervasyon, personel, sezon fiyatları, ek hizmetler, konaklamalar, ödemeler, temizlik kayıtları ve 3 rol için test kullanıcıları.

### 2. Backend (Spring Boot REST API)
- Tüm CRUD (`GET`/`POST`/`PUT`/`DELETE`) uç noktaları ve **Stored Procedure / View** çağrıları (`VeritabaniNesneRepository` + `JdbcTemplate`).
- **JWT Doğrulama:** Spring Security OAuth2 Resource Server `BearerTokenAuthenticationFilter` (`NimbusJwtDecoder`, HS256, `issuer = "otel-rezervasyon"`).
- **Rol Bilgisi:** Token payload’ındaki `rol` claim’i `JwtAuthenticationConverter` ile `ROLE_MISAFIR`, `ROLE_RESEPSIYON`, `ROLE_YONETICI` authority’sine dönüştürülür.
- **Şifre Güvenliği:** `BCryptPasswordEncoder`.
- **Hata Yönetimi:** `GlobalExceptionHandler` validasyon ve veritabanı/trigger/rollback hatalarını düzenli JSON olarak döndürür.
- **CORS:** Frontend erişimi için yapılandırılmıştır.
- **Testler:** 24/24 JUnit / MockMvc / Spring Boot testi (`./mvnw test`).

### 3. Frontend (`frontend/`)
- **Misafir ekranları:** Kayıt/giriş, tarih ve oda tipine göre boş oda arama (`sp_bos_odalar`), rezervasyon yapma/iptal etme, geçmiş konaklamalar.
- **Resepsiyon ekranları:** Günlük giriş/çıkış ve oda durum listesi (`vw_bugun_giris_cikis`, `vw_oda_durum`), misafir yönetimi, rezervasyon onay/iptal, check-in, ek hizmet ekleme, toplam hesaplama, check-out (`NAKIT`/`KART` ve `ROLLBACK` testi), ödemeler, temizlik kayıtları.
- **Yönetici ekranları:** Oda, oda tipi, sezon fiyatı, ek hizmet ve personel CRUD; `islem_log` görüntüleme/filtreleme; **12 aylık doluluk ve gelir raporu + grafik görünümü (ek özellik)**.

---

## Proje Dizin Yapısı

```text
├── database/                         # Tablo, trigger, SP, view, indeks ve örnek veri SQL betikleri
├── docs/
│   ├── er-diyagrami.pdf              # 13 tablolu ER diyagramı
│   └── proje_raporu_taslagi.md       # Proje raporu (3NF, güvenlik, testler, indeks analizi)
├── frontend/
│   ├── index.html                    # Arayüz iskeleti
│   ├── styles.css                    # Arayüz stilleri
│   └── app.js                        # API entegrasyonu, rol ekranları ve SVG grafikler
├── src/main/java/com/otel/otel_rezervasyon/
│   ├── controller/                   # 14 REST controller
│   ├── dto/                          # 15 validasyonlu istek/yanıt DTO
│   ├── entity/                       # 13 JPA entity (3NF şema ile birebir uyumlu)
│   ├── exception/                    # CakismaException, GlobalExceptionHandler
│   ├── repository/                   # 13 JPA repository + VeritabaniNesneRepository (SP/View)
│   ├── security/                     # SecurityConfig, JwtConfig, JwtService, PasswordConfig
│   └── service/                      # 15 service sınıfı
├── src/test/java/                    # 24 birim ve güvenlik testi
└── rezervasyon.postman_collection.json # 7 grup, 42 istek içeren Postman koleksiyonu
```

---

## Kurulum ve Çalıştırma

### 1. Veritabanını Hazırla (MySQL 8)
`otel_rezervasyon` veritabanını oluşturup `database/` altındaki betikleri şu sırayla çalıştırın:

1. `schema.sql`
2. `schema_rezervasyon.sql`
3. `05_alter_table.sql`
4. `06_ek_tablolar.sql`
5. `14_alter_konaklama_fk.sql`
6. `03_triggers.sql`
7. `04_procedures.sql`
8. `07_views.sql`
9. `08_checkout.sql`
10. `09_test_verileri.sql`
11. `10_rezervasyon_test_verileri.sql`
12. `12_ek_veriler.sql`
13. `15_kullanici_seed.sql`

*(İndeks performans ölçümleri için ayrıca `11_indeks_performans.sql` ve `13_indeks_buyuk_test.sql` çalıştırılabilir.)*

### 2. Backend’i Test Et ve Başlat
Java 21 kurulu olmalıdır. Ortam değişkenlerini tanımlayıp çalıştırın:

```bash
export DB_PASSWORD="mysql_root_sifreniz"
export JWT_SECRET="$(openssl rand -base64 32)"

./mvnw test
./mvnw spring-boot:run
```

API `http://localhost:8080` adresinde başlar. `spring.jpa.hibernate.ddl-auto=validate` aktiftir; entity’ler canlı şemaya karşı doğrulanır.

### 3. Frontend’i Aç
`frontend/index.html` dosyasını doğrudan tarayıcıda açabilir veya yerel sunucuyla başlatabilirsiniz:

```bash
python3 -m http.server 5500 --directory frontend
```

### 4. Postman Koleksiyonu
Postman’de **Import** diyerek kök dizindeki [`rezervasyon.postman_collection.json`](rezervasyon.postman_collection.json) dosyasını içe aktarın. **1. Auth (JWT)** klasöründeki giriş istekleri JWT token’ı otomatik olarak `{{token}}` değişkenine kaydeder.

### Hazır Test Hesapları (`database/15_kullanici_seed.sql`)

| Rol | Kullanıcı Adı | Şifre |
|---|---|---|
| `YONETICI` | `yonetici` | `Yonetici123` |
| `RESEPSIYON` | `resepsiyon` | `Resepsiyon123` |
| `MISAFIR` | `misafir1` | `Misafir123` |

---

## API Uç Noktaları ve Rol Yetkileri

| Grup | Uç Nokta | Yetki |
|---|---|---|
| Auth | `POST /api/auth/login`, `POST /api/auth/register` | Herkese açık |
| Boş Oda Arama (SP) | `GET /api/odalar/bos?giris=...&cikis=...&odaTipiId=...` | `MISAFIR`, `RESEPSIYON`, `YONETICI` |
| Katalog Okuma | `GET /api/oda-tipleri/**`, `/api/sezon-fiyatlari/**`, `/api/ek-hizmetler/**` | `MISAFIR`, `RESEPSIYON`, `YONETICI` |
| Misafir Self-Servis | `GET/POST /api/rezervasyonlar/benim`, `PUT /api/rezervasyonlar/{id}/benim-iptal`, `GET /api/konaklamalar/benim` | `MISAFIR` |
| Misafirler | `GET/POST/PUT/DELETE /api/misafirler/**` | `RESEPSIYON`, `YONETICI` |
| Rezervasyonlar | `GET/POST /api/rezervasyonlar`, `GET /{id}`, `GET /misafir/{id}`, `PUT /{id}/onayla`, `PUT /{id}/iptal`, `DELETE /{id}` | `RESEPSIYON`, `YONETICI` |
| Konaklama & SP | `GET /api/konaklamalar`, `POST /checkin`, `GET /{id}/toplam`, `POST /{id}/checkout` | `RESEPSIYON`, `YONETICI` |
| Ek Hizmet / Ödeme / Temizlik | `/api/konaklama-hizmetleri/**`, `/api/odemeler/**`, `/api/temizlik-kayitlari/**` | `RESEPSIYON`, `YONETICI` |
| View Raporları | `GET /api/raporlar/bugun-giris-cikis`, `GET /api/raporlar/oda-durum` | `RESEPSIYON`, `YONETICI` |
| Yönetici CRUD | `POST/PUT/DELETE` `/api/odalar`, `/api/oda-tipleri`, `/api/sezon-fiyatlari`, `/api/ek-hizmetler` ve tüm `/api/personel/**` | `YONETICI` |
| Aylık Rapor (SP) | `GET /api/raporlar/aylik?yil=2026&ay=1` | `YONETICI` |
| İşlem Logları | `GET /api/loglar?tabloAdi=...` | `YONETICI` |

---

## Rapor ve Dokümantasyon
- **ER Diyagramı:** [`docs/er-diyagrami.pdf`](docs/er-diyagrami.pdf)
- **Proje Raporu:** [`docs/proje_raporu_taslagi.md`](docs/proje_raporu_taslagi.md)
