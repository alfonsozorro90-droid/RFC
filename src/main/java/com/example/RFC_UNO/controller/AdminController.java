package com.example.RFC_UNO.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.RFC_UNO.service.AreaService;

@Controller
public class AdminController {

    private final AreaService areaService;

    public AdminController(
            AreaService areaService) {

        this.areaService = areaService;
    }

    @GetMapping("/admin")
    public String admin(Model model) {

        model.addAttribute(
                "areas",
                areaService.listar());

        return "admin";
    }
}