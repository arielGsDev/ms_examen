package com.examen.ariel.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class NombreResponse {
    private final Long id;
    private final String nombre;
    private final int edad;
    private final LocalDate fechaNacimiento;
}
