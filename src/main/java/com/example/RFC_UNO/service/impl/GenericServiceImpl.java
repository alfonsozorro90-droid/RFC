package com.example.RFC_UNO.service.impl;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RFC_UNO.service.GenericService;

public abstract class GenericServiceImpl<T, ID>
        implements GenericService<T, ID> {

    protected JpaRepository<T, ID> repository;

    @Override
    public List<T> listar() {
        return repository.findAll();
    }

    @Override
    public T guardar(T entidad) {
        return repository.save(entidad);
    }

    @Override
    public T buscarPorId(ID id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(ID id) {
        repository.deleteById(id);
    }
}