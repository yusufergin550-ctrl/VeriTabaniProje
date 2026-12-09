package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public class RezervasyonIstek {

    @NotNull(message = "Misafir ID bos olamaz")
    private Long misafirId;

    @NotNull(message = "Oda ID bos olamaz")
    private Long odaId;

    @NotNull(message = "Giris tarihi bos olamaz")
    private LocalDate girisTarihi;

    @NotNull(message = "Cikis tarihi bos olamaz")
    private LocalDate cikisTarihi;

    @Positive(message = "Kisi sayisi sifirdan buyuk olmalidir")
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
