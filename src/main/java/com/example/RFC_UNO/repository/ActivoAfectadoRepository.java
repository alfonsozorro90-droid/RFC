package com.example.RFC_UNO.repository;

import org.springframework.context.annotation.Lazy;

import org.springframework.stereotype.Repository;


import com.example.RFC_UNO.entity.Area;
import com.example.RFC_UNO.generic.GenericRepository;

@Lazy
@Repository
public interface  ActivoAfectadoRepository
        extends GenericRepository<Area, Long> {

}
//hay seria la instancia a la entidad//
