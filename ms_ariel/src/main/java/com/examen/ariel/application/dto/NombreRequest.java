package com.examen.ariel.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class NombreRequest {
    @NotBlank
    private String nombre;

    @NotNull
    @Positive
    private Integer edad;

    @NotNull
    private LocalDate fechaNacimiento;
}
