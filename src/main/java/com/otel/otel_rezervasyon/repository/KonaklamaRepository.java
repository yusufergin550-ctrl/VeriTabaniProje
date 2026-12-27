package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.Konaklama;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface KonaklamaRepository extends JpaRepository<Konaklama, Long> {

    Optional<Konaklama> findByRezervasyonId(Long rezervasyonId);

    boolean existsByRezervasyonId(Long rezervasyonId);

    List<Konaklama> findByRezervasyonMisafirIdOrderByGercekGirisDesc(Long misafirId);
}
