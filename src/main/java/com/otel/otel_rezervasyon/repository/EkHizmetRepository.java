package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.EkHizmet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EkHizmetRepository extends JpaRepository<EkHizmet, Long> {

    boolean existsByHizmetAdi(String hizmetAdi);
}
