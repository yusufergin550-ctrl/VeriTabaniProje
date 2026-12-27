package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "islem_log")
public class IslemLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tablo_adi", nullable = false, length = 50)
    private String tabloAdi;

    @Column(name = "islem_turu", nullable = false, length = 20)
    private String islemTuru;

    @Column(name = "kayit_id", nullable = false)
    private Long kayitId;

    @Column(columnDefinition = "TEXT")
    private String aciklama;

    @Column(insertable = false, updatable = false)
    private LocalDateTime tarih;

    public IslemLog() {
    }

    public Long getId() {
        return id;
    }

    public String getTabloAdi() {
        return tabloAdi;
    }

    public String getIslemTuru() {
        return islemTuru;
    }

    public Long getKayitId() {
        return kayitId;
    }

    public String getAciklama() {
        return aciklama;
    }

    public LocalDateTime getTarih() {
        return tarih;
    }
}
