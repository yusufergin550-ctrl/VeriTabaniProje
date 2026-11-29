package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.Oda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OdaRepository extends JpaRepository<Oda, Long> {
}