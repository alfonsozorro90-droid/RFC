package com.example.RFC_UNO.entity;

import com.example.RFC_UNO.generic.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "areas")
public class Area extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
