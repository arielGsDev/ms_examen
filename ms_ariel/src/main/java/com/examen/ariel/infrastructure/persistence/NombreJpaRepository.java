package com.examen.ariel.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NombreJpaRepository extends JpaRepository<NombreEntity, Long> {
}
