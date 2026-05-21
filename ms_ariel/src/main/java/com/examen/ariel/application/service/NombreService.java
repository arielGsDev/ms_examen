package com.examen.ariel.application.service;

import com.examen.ariel.application.dto.ApellidoClientResponse;
import com.examen.ariel.application.dto.NombreCompletoResponse;
import com.examen.ariel.application.dto.NombreRequest;
import com.examen.ariel.application.dto.NombreResponse;
import com.examen.ariel.application.mapper.NombreMapper;
import com.examen.ariel.domain.model.Nombre;
import com.examen.ariel.domain.ports.NombreRepository;
import com.examen.ariel.infrastructure.client.ApellidoClient;
import com.examen.ariel.infrastructure.exception.NotFoundException;

import java.util.List;

public class NombreService {
    private final NombreRepository repository;
    private final ApellidoClient apellidoClient;

    public NombreService(NombreRepository repository, ApellidoClient apellidoClient) {
        this.repository = repository;
        this.apellidoClient = apellidoClient;
    }

    public List<NombreResponse> findAll() {
        return repository.findAll().stream().map(NombreMapper::toResponse).toList();
    }

    public NombreResponse findById(Long id) {
        Nombre nombre = repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Nombre no encontrado"));
        return NombreMapper.toResponse(nombre);
    }

    public NombreResponse create(NombreRequest request) {
        Nombre nombre = NombreMapper.toDomain(null, request);
        return NombreMapper.toResponse(repository.save(nombre));
    }

    public NombreResponse update(Long id, NombreRequest request) {
        repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Nombre no encontrado"));
        Nombre nombre = NombreMapper.toDomain(id, request);
        return NombreMapper.toResponse(repository.save(nombre));
    }

    public void delete(Long id) {
        repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Nombre no encontrado"));
        repository.deleteById(id);
    }

    public NombreCompletoResponse getNombreCompleto(Long idNombre, Long idApellido) {
        Nombre nombre = repository.findById(idNombre)
            .orElseThrow(() -> new NotFoundException("Nombre no encontrado"));
        ApellidoClientResponse apellido = apellidoClient.findById(idApellido);
        return new NombreCompletoResponse(nombre.getNombre(), apellido.getApellido());
    }
}
