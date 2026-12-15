package org.example.ejerciciojavafx.models;

import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
public class Vehiculo {
    private String matricula;
    private String tipo;
    private String telefono;
    private String propietario;
    private LocalDate fecha;
    private List<Reparacion> reparaciones = new ArrayList<>();
}