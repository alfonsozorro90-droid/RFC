package com.example.RFC_UNO.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.RFC;
import com.example.RFC_UNO.repository.RFCRepository;
import com.example.RFC_UNO.service.RFCService;

@Lazy
@Service
public class RFCServiceImpl
        extends GenericServiceImpl<RFC, Long>
        implements RFCService {

    @Autowired
    public void setRepository(
            RFCRepository repository) {

        super.repository = repository;
    }

    @Autowired
    @Lazy
    private RFCRepository rfcRepository;
}