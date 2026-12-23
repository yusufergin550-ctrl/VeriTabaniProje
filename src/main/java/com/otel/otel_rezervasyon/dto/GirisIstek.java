package com.otel.otel_rezervasyon.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GirisIstek(

    @NotBlank
    @Size(max = 50)
    String kullaniciAdi,

    @NotBlank
    @Size(max = 72)
    String sifre

) {
}