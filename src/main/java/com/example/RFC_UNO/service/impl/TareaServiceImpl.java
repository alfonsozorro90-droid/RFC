package com.example.RFC_UNO.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.Tarea;
import com.example.RFC_UNO.repository.TareaRepository;
import com.example.RFC_UNO.service.TareaService;

@Service
public class TareaServiceImpl
        extends GenericServiceImpl<Tarea, Long>
        implements TareaService {

    @Autowired
    private TareaRepository repository;

    @Autowired
    public void setRepository(
            TareaRepository repository) {

        super.repository = repository;
    }

    @Override
    public List<Tarea> buscarPorEstado(
            String estado) {

        return repository.findByEstado(estado);
    }
}