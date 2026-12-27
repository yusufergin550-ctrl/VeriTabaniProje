package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record SezonFiyatiIstek(
        @NotNull(message = "Oda tipi ID bos olamaz")
        Long odaTipiId,

        @NotNull(message = "Baslangic tarihi bos olamaz")
        LocalDate baslangicTarihi,

        @NotNull(message = "Bitis tarihi bos olamaz")
        LocalDate bitisTarihi,

        @NotNull(message = "Gecelik fiyat bos olamaz")
        @Positive(message = "Gecelik fiyat sifirdan buyuk olmalidir")
        BigDecimal gecelikFiyat
) {
}
