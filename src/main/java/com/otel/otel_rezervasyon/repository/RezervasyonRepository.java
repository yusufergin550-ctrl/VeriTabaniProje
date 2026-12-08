package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.Rezervasyon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RezervasyonRepository extends JpaRepository<Rezervasyon, Long> {

    List<Rezervasyon> findByMisafirId(Long misafirId);
}
