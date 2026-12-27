package com.otel.otel_rezervasyon.repository;

import com.otel.otel_rezervasyon.entity.Personel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonelRepository extends JpaRepository<Personel, Long> {

    List<Personel> findByGorev(String gorev);
}
