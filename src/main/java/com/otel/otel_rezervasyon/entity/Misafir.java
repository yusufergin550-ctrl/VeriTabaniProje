package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "misafirler")
public class Misafir {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String ad;

    @Column(nullable = false, length = 50)
    private String soyad;

    @Column(name = "tc_pasaport_no", nullable = false, unique = true, length = 20)
    private String tcPasaportNo;

    @Column(length = 20)
    private String telefon;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "dogum_tarihi")
    private LocalDate dogumTarihi;

    public Misafir() {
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

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public String getTcPasaportNo() {
        return tcPasaportNo;
    }

    public void setTcPasaportNo(String tcPasaportNo) {
        this.tcPasaportNo = tcPasaportNo;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDogumTarihi() {
        return dogumTarihi;
    }

    public void setDogumTarihi(LocalDate dogumTarihi) {
        this.dogumTarihi = dogumTarihi;
    }
}
