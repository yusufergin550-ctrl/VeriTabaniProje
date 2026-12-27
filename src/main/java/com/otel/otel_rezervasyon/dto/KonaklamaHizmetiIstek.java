package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record KonaklamaHizmetiIstek(
        @NotNull(message = "Konaklama ID bos olamaz")
        Long konaklamaId,

        @NotNull(message = "Ek hizmet ID bos olamaz")
        Long ekHizmetId,

        @Positive(message = "Adet sifirdan buyuk olmalidir")
        int adet,

        LocalDate tarih
) {
}
