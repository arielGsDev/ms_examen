package com.examen.gavilanes.domain.ports;

import com.examen.gavilanes.domain.model.Apellido;

import java.util.List;
import java.util.Optional;

public interface ApellidoRepository {
    List<Apellido> findAll();

    Optional<Apellido> findById(Long id);

    Apellido save(Apellido apellido);

    void deleteById(Long id);
}
