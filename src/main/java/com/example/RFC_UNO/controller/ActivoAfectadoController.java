package com.example.RFC_UNO.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.RFC_UNO.entity.ActivoAfectado;
import com.example.RFC_UNO.service.TipoActivoService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ActivoAfectadoController {

    @Autowired
    private TipoActivoService tipoActivoService;

    @GetMapping("/activo-afectado/nuevo")
    public String nuevo(Model model) {

        model.addAttribute(
                "activo",
                new ActivoAfectado());

        model.addAttribute(
                "tiposActivos",
                tipoActivoService.listar());

        return "activo_afectado/activo_afectado";
        }

    @PostMapping("/activo-afectado/guardar")
    public String guardar(
                ActivoAfectado activo,
               HttpSession session) {

        List<ActivoAfectado> lista =
                (List<ActivoAfectado>)
                session.getAttribute("activos");

        if (lista == null) {
            lista = new ArrayList<>();
        }

        lista.add(activo);

        session.setAttribute(
                "activos",
                lista);

        return "redirect:/rfc/nuevo";
    }
}