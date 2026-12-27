package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "konaklama_hizmetleri")
public class KonaklamaHizmeti {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "konaklama_id", nullable = false)
    private Konaklama konaklama;

    @ManyToOne
    @JoinColumn(name = "ek_hizmet_id", nullable = false)
    private EkHizmet ekHizmet;

    @Column(nullable = false)
    private int adet = 1;

    @Column(nullable = false)
    private LocalDate tarih;

    public KonaklamaHizmeti() {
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

    public EkHizmet getEkHizmet() {
        return ekHizmet;
    }

    public void setEkHizmet(EkHizmet ekHizmet) {
        this.ekHizmet = ekHizmet;
    }

    public int getAdet() {
        return adet;
    }

    public void setAdet(int adet) {
        this.adet = adet;
    }

    public LocalDate getTarih() {
        return tarih;
    }

    public void setTarih(LocalDate tarih) {
        this.tarih = tarih;
    }
}
