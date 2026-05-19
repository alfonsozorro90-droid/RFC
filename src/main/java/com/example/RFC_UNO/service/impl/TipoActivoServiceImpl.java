package com.example.RFC_UNO.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.TipoActivo;
import com.example.RFC_UNO.repository.TipoActivoRepository;
import com.example.RFC_UNO.service.TipoActivoService;

@Service
public class TipoActivoServiceImpl
        extends GenericServiceImpl<TipoActivo, Long>
        implements TipoActivoService {

    @Autowired
    public void setRepository(
            TipoActivoRepository repository) {

        this.repository = repository;
    }
}