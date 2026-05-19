package com.example.RFC_UNO.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.TipoTarea;
import com.example.RFC_UNO.repository.TipoTareaRepository;
import com.example.RFC_UNO.service.TipoTareaService;

@Service
public class TipoTareaServiceImpl
        extends GenericServiceImpl<TipoTarea, Long>
        implements TipoTareaService {



    @Autowired
    public void setRepository(
            TipoTareaRepository repository) {

        super.repository = repository;
    }
}