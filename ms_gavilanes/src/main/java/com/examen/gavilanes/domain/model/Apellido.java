package com.examen.gavilanes.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Apellido {
    private final Long id;
    private final String apellido;
    private final float salario;
    private final boolean activo;
}
