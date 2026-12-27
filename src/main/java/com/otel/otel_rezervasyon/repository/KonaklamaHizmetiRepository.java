package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.KonaklamaHizmeti;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KonaklamaHizmetiRepository extends JpaRepository<KonaklamaHizmeti, Long> {

    List<KonaklamaHizmeti> findByKonaklamaId(Long konaklamaId);
}
