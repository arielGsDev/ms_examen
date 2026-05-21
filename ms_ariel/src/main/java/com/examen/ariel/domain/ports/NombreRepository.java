package com.examen.ariel.domain.ports;

import com.examen.ariel.domain.model.Nombre;

import java.util.List;
import java.util.Optional;

public interface NombreRepository {
    List<Nombre> findAll();

    Optional<Nombre> findById(Long id);

    Nombre save(Nombre nombre);

    void deleteById(Long id);
}
