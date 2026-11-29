package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "odalar")
public class Oda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "oda_numarasi", nullable = false, unique = true)
    private String odaNumarasi;

    private int kat;

    private String durum = "BOS";

    @ManyToOne
    @JoinColumn(name = "oda_tipi_id", nullable = false)
    private OdaTipi odaTipi;

    public Oda() {
    }

    public Long getId() {
        return id;
    }

    public String getOdaNumarasi() {
        return odaNumarasi;
    }

    public void setOdaNumarasi(String odaNumarasi) {
        this.odaNumarasi = odaNumarasi;
    }

    public int getKat() {
        return kat;
    }

    public void setKat(int kat) {
        this.kat = kat;
    }

    public String getDurum() {
        return durum;
    }

    public void setDurum(String durum) {
        this.durum = durum;
    }

    public OdaTipi getOdaTipi() {
        return odaTipi;
    }

    public void setOdaTipi(OdaTipi odaTipi) {
        this.odaTipi = odaTipi;
    }
}