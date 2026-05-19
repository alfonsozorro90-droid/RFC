package com.example.RFC_UNO.service;

import java.util.List;

import com.example.RFC_UNO.entity.Tarea;

public interface TareaService
        extends GenericService<Tarea, Long> {

    List<Tarea> buscarPorEstado(String estado);
}