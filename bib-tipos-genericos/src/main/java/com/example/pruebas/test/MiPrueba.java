package com.example.pruebas.test;

import com.example.pruebas.controller.LibroControlador;
import com.example.pruebas.repository.LibroRepositorio;
import com.example.pruebas.service.LibroServicio;
import com.example.pruebas.vo.LibroVO;
import com.example.pruebas.vo.PeticionVO;

public class MiPrueba {
    public static void main(String[] args) {
        LibroRepositorio repositorio = new LibroRepositorio();
        LibroServicio servicio = new LibroServicio(repositorio);
        LibroControlador controlador = new LibroControlador(servicio);

        LibroVO libro = new LibroVO();
        libro.setId("LIB-001");
        libro.setTitulo("Java con genericos");
        libro.setAutor("Ada Lovelace");

        PeticionVO<LibroVO> solicitud = new PeticionVO<>();
        solicitud.setNombre("firma-de-ejemplo");
        solicitud.setDatos(libro);

        PeticionVO<LibroVO> respuesta = controlador.registrar(solicitud);
        System.out.println("Libro registrado: " + respuesta.getDatos().getTitulo());
        System.out.println("ID: " + respuesta.getDatos().getId());
        System.out.println("Firma: " + respuesta.getNombre());
    }
}