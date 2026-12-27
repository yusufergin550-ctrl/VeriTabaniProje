package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;

public record TemizlikKaydiIstek(
        @NotNull(message = "Oda ID bos olamaz")
        Long odaId,

        @NotNull(message = "Personel ID bos olamaz")
        Long personelId,

        @NotBlank(message = "Durum bos olamaz")
        @Pattern(
                regexp = "BEKLIYOR|TAMAMLANDI",
                message = "Durum BEKLIYOR veya TAMAMLANDI olmalidir"
        )
        String durum
) {
}
