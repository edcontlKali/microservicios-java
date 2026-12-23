package com.example.pruebas.repository;

import com.example.pruebas.vo.PadreVO;

public interface Repositorio<T extends PadreVO> {
    void guardar(T entidad);

    T buscarPorId(String id);
}
