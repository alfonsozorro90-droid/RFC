package com.example.RFC_UNO.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RFC_UNO.entity.RespuestaTarea;
import com.example.RFC_UNO.entity.Tarea;

public interface RespuestaTareaRepository
        extends JpaRepository<RespuestaTarea, Long> {

    List<RespuestaTarea> findByTarea(Tarea tarea);
}