package com.example.RFC_UNO.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RFC_UNO.entity.Tarea;

public interface TareaRepository
        extends JpaRepository<Tarea, Long> {

    List<Tarea> findByEstado(String estado);
}