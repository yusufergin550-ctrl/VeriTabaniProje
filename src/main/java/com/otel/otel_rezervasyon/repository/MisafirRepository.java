package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.Misafir;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MisafirRepository extends JpaRepository<Misafir, Long> {

    boolean existsByEmail(String email);

    boolean existsByTcPasaportNo(String tcPasaportNo);
}