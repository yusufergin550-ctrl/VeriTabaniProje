package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.IslemLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IslemLogRepository extends JpaRepository<IslemLog, Long> {

    List<IslemLog> findAllByOrderByTarihDesc();

    List<IslemLog> findByTabloAdiOrderByTarihDesc(String tabloAdi);
}
