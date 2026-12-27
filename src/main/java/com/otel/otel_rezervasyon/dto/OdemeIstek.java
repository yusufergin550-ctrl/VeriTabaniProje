package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record OdemeIstek(
        @NotNull(message = "Konaklama ID bos olamaz")
        Long konaklamaId,

        @NotNull(message = "Tutar bos olamaz")
        @Positive(message = "Tutar sifirdan buyuk olmalidir")
        BigDecimal tutar,

        @NotBlank(message = "Odeme turu bos olamaz")
        @Pattern(
                regexp = "NAKIT|KART",
                message = "Odeme turu NAKIT veya KART olmalidir"
        )
        String odemeTuru
) {
}
