package com.otel.otel_rezervasyon.dto;

import java.time.LocalDate;

public class RezervasyonIstek {

    private Long misafirId;
    private Long odaId;
    private LocalDate girisTarihi;
    private LocalDate cikisTarihi;
    private int kisiSayisi;

    public Long getMisafirId() {
        return misafirId;
    }

    public void setMisafirId(Long misafirId) {
        this.misafirId = misafirId;
    }

    public Long getOdaId() {
        return odaId;
    }

    public void setOdaId(Long odaId) {
        this.odaId = odaId;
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
}
