package org.example.ejerciciojavafx.models;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Reparacion {
    private LocalDate fecha;
    private String motivo;
    private Double importe;
}