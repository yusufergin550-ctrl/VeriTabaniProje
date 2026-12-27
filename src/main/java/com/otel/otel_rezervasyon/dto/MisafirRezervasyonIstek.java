package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record MisafirRezervasyonIstek(
        @NotNull(message = "Oda ID bos olamaz")
        Long odaId,

        @NotNull(message = "Giris tarihi bos olamaz")
        LocalDate girisTarihi,

        @NotNull(message = "Cikis tarihi bos olamaz")
        LocalDate cikisTarihi,

        @Positive(message = "Kisi sayisi sifirdan buyuk olmalidir")
        int kisiSayisi
) {
}
