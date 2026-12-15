package org.example.ejerciciojavafx.models;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Vehiculo {
    private String matricula;
    private String tipo;
    private String telefono;
    private String propietario;
    private LocalDate fecha;
}