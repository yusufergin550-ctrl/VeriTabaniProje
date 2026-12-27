package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.NotNull;

public record CheckInIstek(
        @NotNull(message = "Rezervasyon ID bos olamaz")
        Long rezervasyonId,

        Long personelId
) {
}
