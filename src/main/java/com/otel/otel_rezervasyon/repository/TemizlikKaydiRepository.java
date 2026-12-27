package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.TemizlikKaydi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TemizlikKaydiRepository extends JpaRepository<TemizlikKaydi, Long> {

    List<TemizlikKaydi> findByOdaIdOrderByTarihDesc(Long odaId);
}
