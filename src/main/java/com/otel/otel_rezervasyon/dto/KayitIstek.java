package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record KayitIstek(

        @NotBlank
        @Size(max = 50)
        String kullaniciAdi,

        @NotBlank
        @Size(min = 8, max = 72)
        String sifre,

        @NotBlank
        @Size(max = 50)
        String ad,

        @NotBlank
        @Size(max = 50)
        String soyad,

        @NotBlank
        @Size(max = 20)
        String tcPasaportNo,

        @Size(max = 20)
        String telefon,

        @NotBlank
        @Email
        @Size(max = 100)
        String email,

        @Past
        LocalDate dogumTarihi

) {
}