USE otel_rezervasyon;

CREATE TABLE IF NOT EXISTS oda_tipleri (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ad VARCHAR(50) NOT NULL UNIQUE,
    aciklama VARCHAR(255),
    kapasite INT NOT NULL,
    temel_fiyat DECIMAL(10,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS odalar (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    oda_numarasi VARCHAR(10) NOT NULL UNIQUE,
    kat INT NOT NULL,
    durum VARCHAR(20) NOT NULL DEFAULT 'BOS',
    oda_tipi_id BIGINT NOT NULL,

    FOREIGN KEY (oda_tipi_id)
        REFERENCES oda_tipleri(id)
);