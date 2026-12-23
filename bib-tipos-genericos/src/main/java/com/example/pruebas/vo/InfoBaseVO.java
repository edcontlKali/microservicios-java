package com.example.pruebas.vo;

import java.io.Serializable;

public class InfoBaseVO implements Serializable {
    private String nombre;

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
}