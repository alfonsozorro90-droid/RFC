package com.example.RFC_UNO.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.RFC_UNO.entity.ProcesoAfectado;
import com.example.RFC_UNO.service.AreaService;
import com.example.RFC_UNO.service.TipoCambioService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProcesoAfectadoController {

    private final AreaService areaService;
    public ProcesoAfectadoController(
            AreaService areaService,
            TipoCambioService tipoCambioService) {

        this.areaService = areaService;
    }

@GetMapping("/proceso-afectado/nuevo")
public String nuevoProceso(Model model) {

    model.addAttribute(
            "proceso",
            new ProcesoAfectado());

    model.addAttribute(
            "areas",
            areaService.listar());

    return "proceso_afectado/proceso_afectado";
}

@PostMapping("/proceso-afectado/guardar")
public String guardarProceso(
        ProcesoAfectado proceso,
        HttpSession session) {

    List<ProcesoAfectado> procesos =
            obtenerProcesosSession(session);

    procesos.add(proceso);

    session.setAttribute(
            "procesos",
            procesos);

    return "redirect:/rfc/nuevo";
}
    

    @SuppressWarnings("unchecked")
    private List<ProcesoAfectado> obtenerProcesosSession(
            HttpSession session) {

        List<ProcesoAfectado> procesos =
                (List<ProcesoAfectado>)
                session.getAttribute("procesos");

        return procesos != null
                ? procesos
                : new ArrayList<>();
        }
}

        

