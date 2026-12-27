package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record OdaTipiIstek(
        @NotBlank(message = "Oda tipi adi bos olamaz")
        @Size(max = 50)
        String ad,

        @Size(max = 255)
        String aciklama,

        @Positive(message = "Kapasite sifirdan buyuk olmalidir")
        int kapasite,

        @NotNull(message = "Temel fiyat bos olamaz")
        @Positive(message = "Temel fiyat sifirdan buyuk olmalidir")
        BigDecimal temelFiyat
) {
}
