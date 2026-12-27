package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record PersonelIstek(
        @NotBlank(message = "Ad bos olamaz")
        @Size(max = 50)
        String ad,

        @NotBlank(message = "Soyad bos olamaz")
        @Size(max = 50)
        String soyad,

        @NotBlank(message = "Gorev bos olamaz")
        @Pattern(
                regexp = "RESEPSIYON|KAT_GOREVLISI|YONETICI",
                message = "Gorev RESEPSIYON, KAT_GOREVLISI veya YONETICI olmalidir"
        )
        String gorev,

        @NotNull(message = "Ise giris tarihi bos olamaz")
        LocalDate iseGirisTarihi
) {
}
