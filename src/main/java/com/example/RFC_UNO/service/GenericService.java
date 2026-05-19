package com.example.RFC_UNO.service;

import java.util.List;

public interface GenericService<T, ID> {

    List<T> listar();

    T guardar(T entidad);

    T buscarPorId(ID id);

    void eliminar(ID id);
}