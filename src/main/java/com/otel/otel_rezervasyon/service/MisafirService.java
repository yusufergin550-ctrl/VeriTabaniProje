package com.otel.otel_rezervasyon.service;

import com.otel.otel_rezervasyon.entity.Misafir;
import com.otel.otel_rezervasyon.repository.MisafirRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MisafirService {

    private final MisafirRepository repository;

    public MisafirService(MisafirRepository repository) {
        this.repository = repository;
    }

    public List<Misafir> tumunuGetir() {
        return repository.findAll();
    }

    public Misafir kaydet(Misafir misafir) {
        return repository.save(misafir);
    }
}
