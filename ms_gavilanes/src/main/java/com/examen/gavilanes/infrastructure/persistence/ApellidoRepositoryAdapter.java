package com.examen.gavilanes.infrastructure.persistence;

import com.examen.gavilanes.domain.model.Apellido;
import com.examen.gavilanes.domain.ports.ApellidoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ApellidoRepositoryAdapter implements ApellidoRepository {
    private final ApellidoJpaRepository jpaRepository;

    public ApellidoRepositoryAdapter(ApellidoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Apellido> findAll() {
        return jpaRepository.findAll().stream()
            .map(ApellidoEntityMapper::toDomain)
            .toList();
    }

    @Override
    public Optional<Apellido> findById(Long id) {
        return jpaRepository.findById(id).map(ApellidoEntityMapper::toDomain);
    }

    @Override
    public Apellido save(Apellido apellido) {
        ApellidoEntity entity = ApellidoEntityMapper.toEntity(apellido);
        ApellidoEntity saved = jpaRepository.save(entity);
        return ApellidoEntityMapper.toDomain(saved);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
