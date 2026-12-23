package com.example.pruebas.controller;

import java.util.Objects;

import com.example.pruebas.service.Servicio;
import com.example.pruebas.vo.LibroVO;
import com.example.pruebas.vo.PeticionVO;

public class LibroControlador {
    private final Servicio<LibroVO> servicio;

    public LibroControlador(Servicio<LibroVO> servicio) {
        this.servicio = Objects.requireNonNull(servicio, "El servicio es obligatorio");
    }

    public PeticionVO<LibroVO> registrar(PeticionVO<LibroVO> solicitud) {
        return servicio.procesar(solicitud);
    }
}
