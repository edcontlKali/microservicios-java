package com.example.pruebas.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import com.example.pruebas.vo.LibroVO;

public class LibroRepositorio implements Repositorio<LibroVO> {
    private final Map<String, LibroVO> libros = new HashMap<>();

    @Override
    public void guardar(LibroVO libro) {
        Objects.requireNonNull(libro, "El libro es obligatorio");
        Objects.requireNonNull(libro.getId(), "El ID del libro es obligatorio");
        libros.put(libro.getId(), libro);
    }

    @Override
    public LibroVO buscarPorId(String id) {
        return libros.get(id);
    }
}
