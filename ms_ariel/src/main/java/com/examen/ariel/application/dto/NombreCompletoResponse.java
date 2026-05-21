package com.examen.ariel.application.dto;

import lombok.Getter;

@Getter
public class NombreCompletoResponse {
    private final String nombre;
    private final String apellido;
    private final String nombreCompleto;

    public NombreCompletoResponse(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nombreCompleto = nombre + " " + apellido;
    }
}
