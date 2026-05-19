package com.example.RFC_UNO.generic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.RFC_UNO.service.GenericService;

import java.util.List;

public abstract class GenericController<T, ID> {

    @Autowired
    protected GenericService<T, ID> service;

    protected abstract String getFolder();
    protected abstract String getEntityName();
    protected abstract T crearInstancia();

    @GetMapping
    public String listar(Model model) {
        List<T> lista = service.listar();
        model.addAttribute(getEntityName(), lista);
        return getFolder() + "/listar";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute(getEntityName(), crearInstancia());
        return getFolder() + "/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute T entidad) {
        service.guardar(entidad);
        return "redirect:/" + getFolder();
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable ID id) {
        service.eliminar(id);
        return "redirect:/" + getFolder();
    }
}