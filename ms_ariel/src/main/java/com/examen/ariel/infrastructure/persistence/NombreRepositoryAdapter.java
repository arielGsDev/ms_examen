package com.examen.ariel.infrastructure.persistence;

import com.examen.ariel.domain.model.Nombre;
import com.examen.ariel.domain.ports.NombreRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class NombreRepositoryAdapter implements NombreRepository {
    private final NombreJpaRepository jpaRepository;

    public NombreRepositoryAdapter(NombreJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Nombre> findAll() {
        return jpaRepository.findAll().stream()
            .map(NombreEntityMapper::toDomain)
            .toList();
    }

    @Override
    public Optional<Nombre> findById(Long id) {
        return jpaRepository.findById(id).map(NombreEntityMapper::toDomain);
    }

    @Override
    public Nombre save(Nombre nombre) {
        NombreEntity entity = NombreEntityMapper.toEntity(nombre);
        NombreEntity saved = jpaRepository.save(entity);
        return NombreEntityMapper.toDomain(saved);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
