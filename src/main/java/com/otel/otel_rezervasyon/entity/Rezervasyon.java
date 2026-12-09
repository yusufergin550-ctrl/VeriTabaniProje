package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "rezervasyonlar")
public class Rezervasyon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "misafir_id", nullable = false)
    private Misafir misafir;

    @ManyToOne
    @JoinColumn(name = "oda_id", nullable = false)
    private Oda oda;

    @Column(name = "giris_tarihi", nullable = false)
    private LocalDate girisTarihi;

    @Column(name = "cikis_tarihi", nullable = false)
    private LocalDate cikisTarihi;

    @Column(name = "kisi_sayisi", nullable = false)
    private int kisiSayisi;

    private String durum = "BEKLEMEDE";

@Column(name = "indirim_orani", nullable = false)
private java.math.BigDecimal indirimOrani = java.math.BigDecimal.ZERO;

    @Column(name = "olusturma_tarihi", insertable = false, updatable = false)
    private LocalDateTime olusturmaTarihi;

    public Rezervasyon() {
    }

    public Long getId() {
        return id;
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public void setMisafir(Misafir misafir) {
        this.misafir = misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public void setOda(Oda oda) {
        this.oda = oda;
    }

    public LocalDate getGirisTarihi() {
        return girisTarihi;
    }

    public void setGirisTarihi(LocalDate girisTarihi) {
        this.girisTarihi = girisTarihi;
    }

    public LocalDate getCikisTarihi() {
        return cikisTarihi;
    }

    public void setCikisTarihi(LocalDate cikisTarihi) {
        this.cikisTarihi = cikisTarihi;
    }

    public int getKisiSayisi() {
        return kisiSayisi;
    }

    public void setKisiSayisi(int kisiSayisi) {
        this.kisiSayisi = kisiSayisi;
    }

    public String getDurum() {
        return durum;
    }

    public void setDurum(String durum) {
        this.durum = durum;
    }

    public LocalDateTime getOlusturmaTarihi() {
        return olusturmaTarihi;
    }
public java.math.BigDecimal getIndirimOrani() {
    return indirimOrani;
}

public void setIndirimOrani(java.math.BigDecimal indirimOrani) {
    this.indirimOrani = indirimOrani;
}
}
