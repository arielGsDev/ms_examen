package com.examen.gavilanes.infrastructure.persistence;

import com.examen.gavilanes.domain.model.Apellido;

public class ApellidoEntityMapper {
    private ApellidoEntityMapper() {
    }

    public static ApellidoEntity toEntity(Apellido apellido) {
        ApellidoEntity entity = new ApellidoEntity();
        entity.setId(apellido.getId());
        entity.setApellido(apellido.getApellido());
        entity.setSalario(apellido.getSalario());
        entity.setActivo(apellido.isActivo());
        return entity;
    }

    public static Apellido toDomain(ApellidoEntity entity) {
        return new Apellido(
            entity.getId(),
            entity.getApellido(),
            entity.getSalario(),
            Boolean.TRUE.equals(entity.getActivo())
        );
    }
}
