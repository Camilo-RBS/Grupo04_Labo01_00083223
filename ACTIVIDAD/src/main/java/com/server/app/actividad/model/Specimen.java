package com.server.app.actividad.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Specimen {

    private String nombre;
    private String virusBase;
    private int nivelPeligro;
    private String puntoDebil;
    private String estado;
}