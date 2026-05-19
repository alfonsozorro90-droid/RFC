package com.example.RFC_UNO.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.TipoCambio;
import com.example.RFC_UNO.repository.TipoCambioRepository;
import com.example.RFC_UNO.service.TipoCambioService;

@Service
public class TipoCambioServiceImpl
        extends GenericServiceImpl<TipoCambio, Long>
        implements TipoCambioService {



    @Autowired
    public void setRepository(
            TipoCambioRepository repository) {

        super.repository = repository;
    }
}