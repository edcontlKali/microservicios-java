package com.example.pruebas.vo;

public class PeticionVO<T extends PadreVO> extends InfoBaseVO {
    
    private T datos;

    public T getDatos() {
        return datos;
    }
    public void setDatos(T datos) {
        this.datos = datos;
    } 
}