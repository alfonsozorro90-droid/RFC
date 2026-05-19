package com.example.RFC_UNO.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.Area;
import com.example.RFC_UNO.repository.AreaRepository;
import com.example.RFC_UNO.service.AreaService;

@Lazy
@Service
public class AreaServiceImpl
        extends GenericServiceImpl<Area, Long>
        implements AreaService {

    @Autowired
    public void setRepository(
            AreaRepository repository) {

        super.repository = repository;
    }

    @Autowired
    @Lazy
    private AreaRepository areaRepository;
}