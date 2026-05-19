package com.example.RFC_UNO.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RFC_UNO.entity.RFC;

public interface RFCRepository
        extends JpaRepository<RFC, Long> {


List<RFC> findByEstado(String estado);
        }
