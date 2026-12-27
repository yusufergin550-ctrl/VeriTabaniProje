package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record EkHizmetIstek(
        @NotBlank(message = "Hizmet adi bos olamaz")
        @Size(max = 100)
        String hizmetAdi,

        @NotNull(message = "Birim fiyat bos olamaz")
        @PositiveOrZero(message = "Birim fiyat negatif olamaz")
        BigDecimal birimFiyat
) {
}
