package com.examen.ariel.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class Nombre {
    private final Long id;
    private final String nombre;
    private final int edad;
    private final LocalDate fechaNacimiento;
}
