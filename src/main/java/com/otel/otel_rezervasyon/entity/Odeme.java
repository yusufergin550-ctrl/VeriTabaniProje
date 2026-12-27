package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "odemeler")
public class Odeme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "konaklama_id", nullable = false)
    private Konaklama konaklama;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal tutar;

    @Column(name = "odeme_turu", nullable = false, length = 20)
    private String odemeTuru;

    @Column(insertable = false, updatable = false)
    private LocalDateTime tarih;

    public Odeme() {
    }

    public Long getId() {
        return id;
    }

    public Konaklama getKonaklama() {
        return konaklama;
    }

    public void setKonaklama(Konaklama konaklama) {
        this.konaklama = konaklama;
    }

    public BigDecimal getTutar() {
        return tutar;
    }

    public void setTutar(BigDecimal tutar) {
        this.tutar = tutar;
    }

    public String getOdemeTuru() {
        return odemeTuru;
    }

    public void setOdemeTuru(String odemeTuru) {
        this.odemeTuru = odemeTuru;
    }

    public LocalDateTime getTarih() {
        return tarih;
    }
}
