package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "sezon_fiyatlari")
public class SezonFiyati {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "oda_tipi_id", nullable = false)
    private OdaTipi odaTipi;

    @Column(name = "baslangic_tarihi", nullable = false)
    private LocalDate baslangicTarihi;

    @Column(name = "bitis_tarihi", nullable = false)
    private LocalDate bitisTarihi;

    @Column(name = "gecelik_fiyat", nullable = false, precision = 10, scale = 2)
    private BigDecimal gecelikFiyat;

    public SezonFiyati() {
    }

    public Long getId() {
        return id;
    }

    public OdaTipi getOdaTipi() {
        return odaTipi;
    }

    public void setOdaTipi(OdaTipi odaTipi) {
        this.odaTipi = odaTipi;
    }

    public LocalDate getBaslangicTarihi() {
        return baslangicTarihi;
    }

    public void setBaslangicTarihi(LocalDate baslangicTarihi) {
        this.baslangicTarihi = baslangicTarihi;
    }

    public LocalDate getBitisTarihi() {
        return bitisTarihi;
    }

    public void setBitisTarihi(LocalDate bitisTarihi) {
        this.bitisTarihi = bitisTarihi;
    }

    public BigDecimal getGecelikFiyat() {
        return gecelikFiyat;
    }

    public void setGecelikFiyat(BigDecimal gecelikFiyat) {
        this.gecelikFiyat = gecelikFiyat;
    }
}
