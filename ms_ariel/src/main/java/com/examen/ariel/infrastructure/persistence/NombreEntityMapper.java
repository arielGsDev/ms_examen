package com.examen.ariel.infrastructure.persistence;

import com.examen.ariel.domain.model.Nombre;

public class NombreEntityMapper {
    private NombreEntityMapper() {
    }

    public static NombreEntity toEntity(Nombre nombre) {
        NombreEntity entity = new NombreEntity();
        entity.setId(nombre.getId());
        entity.setNombre(nombre.getNombre());
        entity.setEdad(nombre.getEdad());
        entity.setFechaNacimiento(nombre.getFechaNacimiento());
        return entity;
    }

    public static Nombre toDomain(NombreEntity entity) {
        return new Nombre(
            entity.getId(),
            entity.getNombre(),
            entity.getEdad(),
            entity.getFechaNacimiento()
        );
    }
}
