package com.examen.gavilanes.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApellidoResponse {
    private final Long id;
    private final String apellido;
    private final float salario;
    private final boolean activo;
}
