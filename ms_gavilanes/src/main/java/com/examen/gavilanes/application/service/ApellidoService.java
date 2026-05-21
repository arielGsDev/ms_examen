package com.examen.gavilanes.application.service;

import com.examen.gavilanes.application.dto.ApellidoRequest;
import com.examen.gavilanes.application.dto.ApellidoResponse;
import com.examen.gavilanes.application.mapper.ApellidoMapper;
import com.examen.gavilanes.domain.model.Apellido;
import com.examen.gavilanes.domain.ports.ApellidoRepository;
import com.examen.gavilanes.infrastructure.exception.NotFoundException;

import java.util.List;

public class ApellidoService {
    private final ApellidoRepository repository;

    public ApellidoService(ApellidoRepository repository) {
        this.repository = repository;
    }

    public List<ApellidoResponse> findAll() {
        return repository.findAll().stream().map(ApellidoMapper::toResponse).toList();
    }

    public ApellidoResponse findById(Long id) {
        Apellido apellido = repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Apellido no encontrado"));
        return ApellidoMapper.toResponse(apellido);
    }

    public ApellidoResponse create(ApellidoRequest request) {
        Apellido apellido = ApellidoMapper.toDomain(null, request, true);
        return ApellidoMapper.toResponse(repository.save(apellido));
    }

    public ApellidoResponse update(Long id, ApellidoRequest request) {
        repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Apellido no encontrado"));
        Apellido apellido = ApellidoMapper.toDomain(id, request, true);
        return ApellidoMapper.toResponse(repository.save(apellido));
    }

    public void delete(Long id) {
        repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Apellido no encontrado"));
        repository.deleteById(id);
    }
}
