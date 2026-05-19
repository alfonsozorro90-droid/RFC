package com.example.RFC_UNO.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.RFC_UNO.entity.RespuestaTarea;
import com.example.RFC_UNO.entity.Tarea;
import com.example.RFC_UNO.service.AreaService;
import com.example.RFC_UNO.service.RespuestaTareaService;
import com.example.RFC_UNO.service.TareaService;
import com.example.RFC_UNO.service.TipoTareaService;

@Controller
public class TareaController {

    private final TareaService tareaService;

    private final TipoTareaService tipoTareaService;

    private final AreaService areaService;

    private final RespuestaTareaService respuestaService;

    public TareaController(
            TareaService tareaService,
            TipoTareaService tipoTareaService,
            AreaService areaService,
            RespuestaTareaService respuestaService) {

        this.tareaService = tareaService;
        this.tipoTareaService = tipoTareaService;
        this.areaService = areaService;
        this.respuestaService = respuestaService;
    }

    // ===================================
    // FORMULARIO NUEVA TAREA
    // ===================================

    @GetMapping("/tareas/nueva")
    public String nuevaTarea(Model model) {

        model.addAttribute(
                "tarea",
                new Tarea());

        model.addAttribute(
                "areas",
                areaService.listar());

        model.addAttribute(
                "tipos",
                tipoTareaService.listar());

        return "tareas/asignar_tarea";
    }

    // ===================================
    // GUARDAR TAREA
    // ===================================

    @PostMapping("/tareas/guardar")
    public String guardarTarea(
            Tarea tarea) {

        tarea.setEstado("Pendiente");

        tarea.setEstado(Tarea.ESTADO_PENDIENTE);
        tarea.setFecha(LocalDate.now());

        tareaService.guardar(tarea);

        return "redirect:/tareas";
    }

    // ===================================
    // LISTAR TAREAS
    // ===================================

    @GetMapping("/tareas")
    public String listarTareas(Model model) {

        model.addAttribute(
                "tareas",
                tareaService.listar());

        return "tareas/mis_tareas";
    }

    // ===================================
    // FORM RESPONDER
    // ===================================

    @GetMapping("/tareas/responder/{id}")
    public String responderTarea(
            @PathVariable Long id,
            Model model) {

        Tarea tarea =
                tareaService.buscarPorId(id);

        model.addAttribute(
                "tarea",
                tarea);

        model.addAttribute(
                "respuesta",
                new RespuestaTarea());

        return "tareas/responder_tarea";
    }
  @PostMapping("/tareas/responder/guardar")
public String guardarRespuesta(
        Long tareaId,
        String descripcionRespuesta,
        org.springframework.web.multipart.MultipartFile foto) throws Exception {

    Tarea tarea = tareaService.buscarPorId(tareaId);

    RespuestaTarea respuesta = new RespuestaTarea();

    respuesta.setTarea(tarea);
    respuesta.setDescripcionRespuesta(descripcionRespuesta);
    respuesta.setFechaRespuesta(java.time.LocalDate.now());

    // =========================
    // GUARDAR IMAGEN
    // =========================

    if (foto != null && !foto.isEmpty()) {

        String nombreArchivo =
                System.currentTimeMillis() + "_" + foto.getOriginalFilename();

        String ruta = "uploads/" + nombreArchivo;

        java.nio.file.Path path =
                java.nio.file.Paths.get(ruta);

        java.nio.file.Files.createDirectories(path.getParent());

        java.nio.file.Files.write(path, foto.getBytes());

        respuesta.setRutaImagen(ruta);
    }

    respuestaService.guardar(respuesta);

    // =========================
    // CAMBIAR ESTADO
    // =========================

    tarea.setEstado(Tarea.ESTADO_RESPONDIDA);
    tareaService.guardar(tarea);

    return "redirect:/tareas";
}
@GetMapping("/tareas/{id}/respuestas")
public String verRespuestas(
        @PathVariable Long id,
        Model model) {

    Tarea tarea = tareaService.buscarPorId(id);

    model.addAttribute("tarea", tarea);

    model.addAttribute(
            "respuestas",
            respuestaService.buscarPorTarea(tarea));

    return "tareas/respuestas_tarea";
}
}