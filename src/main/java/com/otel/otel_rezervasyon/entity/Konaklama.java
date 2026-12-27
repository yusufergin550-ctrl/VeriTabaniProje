package com.otel.otel_rezervasyon.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "konaklamalar")
public class Konaklama {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "rezervasyon_id", nullable = false, unique = true)
    private Rezervasyon rezervasyon;

    @Column(name = "gercek_giris", nullable = false)
    private LocalDateTime gercekGiris;

    @Column(name = "gercek_cikis")
    private LocalDateTime gercekCikis;

    @ManyToOne
    @JoinColumn(name = "personel_id")
    private Personel personel;

    public Konaklama() {
    }

    public Long getId() {
        return id;
    }

    public Rezervasyon getRezervasyon() {
        return rezervasyon;
    }

    public void setRezervasyon(Rezervasyon rezervasyon) {
        this.rezervasyon = rezervasyon;
    }

    public LocalDateTime getGercekGiris() {
        return gercekGiris;
    }

    public void setGercekGiris(LocalDateTime gercekGiris) {
        this.gercekGiris = gercekGiris;
    }

    public LocalDateTime getGercekCikis() {
        return gercekCikis;
    }

    public void setGercekCikis(LocalDateTime gercekCikis) {
        this.gercekCikis = gercekCikis;
    }

    public Personel getPersonel() {
        return personel;
    }

    public void setPersonel(Personel personel) {
        this.personel = personel;
    }
}
