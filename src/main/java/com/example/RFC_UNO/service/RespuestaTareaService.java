package com.example.RFC_UNO.service;

import java.util.List;

import com.example.RFC_UNO.entity.RespuestaTarea;
import com.example.RFC_UNO.entity.Tarea;

public interface RespuestaTareaService
        extends GenericService<RespuestaTarea, Long> {

    List<RespuestaTarea> buscarPorTarea(Tarea tarea);
}
