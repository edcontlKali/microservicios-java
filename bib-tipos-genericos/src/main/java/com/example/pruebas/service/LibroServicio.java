package com.example.pruebas.service;

import java.util.Objects;

import com.example.pruebas.repository.Repositorio;
import com.example.pruebas.vo.LibroVO;
import com.example.pruebas.vo.PeticionVO;

public class LibroServicio implements Servicio<LibroVO> {
    private final Repositorio<LibroVO> repositorio;

    public LibroServicio(Repositorio<LibroVO> repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio, "El repositorio es obligatorio");
    }

    @Override
    public PeticionVO<LibroVO> procesar(PeticionVO<LibroVO> solicitud) {
        Objects.requireNonNull(solicitud, "La solicitud es obligatoria");
        LibroVO libro = Objects.requireNonNull(solicitud.getDatos(), "Los datos del libro son obligatorios");
        repositorio.guardar(libro);
        return solicitud;
    }
}
