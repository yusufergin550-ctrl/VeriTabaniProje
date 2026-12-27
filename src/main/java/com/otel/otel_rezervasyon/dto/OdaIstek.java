package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;

public record OdaIstek(
        @NotBlank(message = "Oda numarasi bos olamaz")
        @Size(max = 10)
        String odaNumarasi,

        @NotNull(message = "Kat bos olamaz")
        Integer kat,

        @Pattern(
                regexp = "BOS|DOLU|TEMIZLIKTE|BAKIMDA",
                message = "Durum BOS, DOLU, TEMIZLIKTE veya BAKIMDA olmalidir"
        )
        String durum,

        @NotNull(message = "Oda tipi ID bos olamaz")
        Long odaTipiId
) {
}
