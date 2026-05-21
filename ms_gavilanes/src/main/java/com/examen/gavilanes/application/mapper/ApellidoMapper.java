package com.examen.gavilanes.application.mapper;

import com.examen.gavilanes.application.dto.ApellidoRequest;
import com.examen.gavilanes.application.dto.ApellidoResponse;
import com.examen.gavilanes.domain.model.Apellido;

public class ApellidoMapper {
    private ApellidoMapper() {
    }

    public static Apellido toDomain(Long id, ApellidoRequest request, boolean defaultActivo) {
        boolean activo = request.getActivo() != null ? request.getActivo() : defaultActivo;
        return new Apellido(id, request.getApellido(), request.getSalario(), activo);
    }

    public static ApellidoResponse toResponse(Apellido apellido) {
        return new ApellidoResponse(
            apellido.getId(),
            apellido.getApellido(),
            apellido.getSalario(),
            apellido.isActivo()
        );
    }
}
