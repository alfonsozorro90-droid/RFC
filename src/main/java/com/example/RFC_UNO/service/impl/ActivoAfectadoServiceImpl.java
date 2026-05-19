package com.example.RFC_UNO.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.ActivoAfectado;
import com.example.RFC_UNO.repository.ActivoAfectadoRepository;
import com.example.RFC_UNO.service.ActivoAfectadoService;

@Lazy
@Service
public class ActivoAfectadoServiceImpl
        extends GenericServiceImpl<ActivoAfectado, Long>
        implements ActivoAfectadoService {

    @Autowired
    public void setRepository(
            JpaRepository<ActivoAfectado, Long> repository) {

        super.repository = repository;
    }

    @Autowired
    @Lazy
    private ActivoAfectadoRepository activoAfectadoRepository;
}