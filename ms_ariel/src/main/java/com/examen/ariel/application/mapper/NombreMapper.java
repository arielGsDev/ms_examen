package com.examen.ariel.application.mapper;

import com.examen.ariel.application.dto.NombreRequest;
import com.examen.ariel.application.dto.NombreResponse;
import com.examen.ariel.domain.model.Nombre;

public class NombreMapper {
    private NombreMapper() {
    }

    public static Nombre toDomain(Long id, NombreRequest request) {
        return new Nombre(id, request.getNombre(), request.getEdad(), request.getFechaNacimiento());
    }

    public static NombreResponse toResponse(Nombre nombre) {
        return new NombreResponse(
            nombre.getId(),
            nombre.getNombre(),
            nombre.getEdad(),
            nombre.getFechaNacimiento()
        );
    }
}
