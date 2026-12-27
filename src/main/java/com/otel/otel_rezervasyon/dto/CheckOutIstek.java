package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.NotBlank;

public record CheckOutIstek(
        @NotBlank(message = "Odeme turu bos olamaz")
        String odemeTuru,

        Long personelId
) {
}
