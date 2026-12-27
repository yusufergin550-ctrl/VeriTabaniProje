package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.SezonFiyati;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SezonFiyatiRepository extends JpaRepository<SezonFiyati, Long> {

    List<SezonFiyati> findByOdaTipiIdOrderByBaslangicTarihiAsc(Long odaTipiId);
}
