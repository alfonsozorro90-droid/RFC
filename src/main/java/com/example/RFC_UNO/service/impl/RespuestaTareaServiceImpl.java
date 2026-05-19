package com.example.RFC_UNO.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.RespuestaTarea;
import com.example.RFC_UNO.entity.Tarea;
import com.example.RFC_UNO.repository.RespuestaTareaRepository;
import com.example.RFC_UNO.service.RespuestaTareaService;

@Service
public class RespuestaTareaServiceImpl
        extends GenericServiceImpl<RespuestaTarea, Long>
        implements RespuestaTareaService {

    @Autowired
    private RespuestaTareaRepository repository;

    @Autowired
    public void setRepository(
            RespuestaTareaRepository repository) {

        super.repository = repository;
    }

    @Override
    public List<RespuestaTarea> buscarPorTarea(
            Tarea tarea) {

        return repository.findByTarea(tarea);
    }
}