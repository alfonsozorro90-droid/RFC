package com.example.RFC_UNO.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.ProcesoAfectado;
import com.example.RFC_UNO.repository.ProcesoAfectadoRepository;
import com.example.RFC_UNO.service.ProcesoAfectadoService;

@Lazy
@Service
public class ProcesoAfectadoServiceImpl
        extends GenericServiceImpl<ProcesoAfectado, Long>
        implements ProcesoAfectadoService {

    @Autowired
    public void setRepository(
            ProcesoAfectadoRepository repository) {

        super.repository = repository;
    }

    @Autowired
    @Lazy
    private ProcesoAfectadoRepository procesoAfectadoRepository;
}