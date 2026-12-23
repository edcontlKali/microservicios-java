package com.example.pruebas.service;

import com.example.pruebas.vo.PadreVO;
import com.example.pruebas.vo.PeticionVO;

public interface Servicio<T extends PadreVO> {
    PeticionVO<T> procesar(PeticionVO<T> solicitud);
}
