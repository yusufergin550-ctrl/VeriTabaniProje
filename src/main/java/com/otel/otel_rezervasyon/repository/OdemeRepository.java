package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.Odeme;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OdemeRepository extends JpaRepository<Odeme, Long> {

    List<Odeme> findByKonaklamaId(Long konaklamaId);
}
