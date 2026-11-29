package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.entity.Oda;
import com.otel.otel_rezervasyon.repository.OdaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OdaService {

    private final OdaRepository repository;

    public OdaService(OdaRepository repository) {
        this.repository = repository;
    }

    public List<Oda> tumunuGetir() {
        return repository.findAll();
    }

    public Oda kaydet(Oda oda) {
        return repository.save(oda);
    }
}