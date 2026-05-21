package com.examen.ariel.application.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApellidoClientResponse {
    private Long id;
    private String apellido;
    private float salario;
    private boolean activo;
}
