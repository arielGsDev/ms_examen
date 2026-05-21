package com.examen.gavilanes.application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApellidoRequest {
    @NotBlank
    private String apellido;

    @NotNull
    @Min(0)
    private Float salario;

    private Boolean activo;
}
