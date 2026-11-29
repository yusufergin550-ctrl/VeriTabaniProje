package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "oda_tipleri")
public class OdaTipi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String ad;

    private String aciklama;

    @Column(nullable = false)
    private int kapasite;

    @Column(name = "temel_fiyat", nullable = false)
    private BigDecimal temelFiyat;

    public OdaTipi() {
    }

    public OdaTipi(String ad, String aciklama, int kapasite, BigDecimal temelFiyat) {
        this.ad = ad;
        this.aciklama = aciklama;
        this.kapasite = kapasite;
        this.temelFiyat = temelFiyat;
    }

    public Long getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public int getKapasite() {
        return kapasite;
    }

    public void setKapasite(int kapasite) {
        this.kapasite = kapasite;
    }

    public BigDecimal getTemelFiyat() {
        return temelFiyat;
    }

    public void setTemelFiyat(BigDecimal temelFiyat) {
        this.temelFiyat = temelFiyat;
    }
}