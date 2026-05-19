package com.example.RFC_UNO.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.RFC_UNO.entity.ActivoAfectado;
import com.example.RFC_UNO.entity.ProcesoAfectado;
import com.example.RFC_UNO.entity.RFC;
import com.example.RFC_UNO.repository.RFCRepository;
import com.example.RFC_UNO.service.AreaService;
import com.example.RFC_UNO.service.EmailService;
import com.example.RFC_UNO.service.RFCService;
import com.example.RFC_UNO.service.TipoCambioService;

import jakarta.servlet.http.HttpSession;
import com.example.RFC_UNO.service.EmailTemplateService;

@Controller
public class RFCController {

    private static final String SESSION_PROCESOS =
            "procesos";

    private static final String SESSION_ACTIVOS =
            "activos";

    private final RFCService rfcService;

    private final AreaService areaService;

    private final TipoCambioService tipoCambioService;

    private final RFCRepository rfcRepository;

    private final EmailService emailService;

    private final EmailTemplateService emailTemplateService;

    public RFCController(

            RFCService rfcService,

            AreaService areaService,

            TipoCambioService tipoCambioService,

            RFCRepository rfcRepository,

EmailService emailService,
EmailTemplateService emailTemplateService) {

        this.rfcService = rfcService;

        this.areaService = areaService;

        this.tipoCambioService =
                tipoCambioService;

        this.rfcRepository =
                rfcRepository;

        this.emailService =
                emailService;

        this.emailTemplateService =
                emailTemplateService;
    }

    @GetMapping("/rfc/nuevo")
    public String nuevoRFC(
            Model model,
            HttpSession session) {

        model.addAttribute(
                "rfc",
                new RFC());

        model.addAttribute(
                "areas",
                areaService.listar());

        model.addAttribute(
                "tipos",
                tipoCambioService.listar());

        model.addAttribute(
                "procesos",
                session.getAttribute(
                        SESSION_PROCESOS));

        model.addAttribute(
                "activos",
                session.getAttribute(
                        SESSION_ACTIVOS));

        return "rfc/formulario";
    }

    @PostMapping("/rfc/guardar")
    public String guardarRFC(
            RFC rfc,
            HttpSession session) {

        List<ProcesoAfectado> procesos =
                obtenerProcesosSession(
                        session);

        List<ActivoAfectado> activos =
                obtenerActivosSession(
                        session);

        // =========================
        // PROCESOS
        // =========================

        for (ProcesoAfectado proceso : procesos) {

            proceso.setRfc(rfc);
        }

        rfc.setProcesos(procesos);

        // =========================
        // ACTIVOS
        // =========================

        for (ActivoAfectado activo : activos) {

            activo.setRfc(rfc);
        }

        rfc.setActivos(activos);

        // =========================
        // ESTADO
        // =========================

        rfc.setEstado("PENDIENTE");

        // =========================
        // GUARDAR
        // =========================

        rfcService.guardar(rfc);

        // =========================
        // ENVIAR CORREO ADMIN
        // =========================


        String mensaje =

        emailTemplateService
        .generarCorreoNuevoRFC(rfc);

                emailService.enviarCorreoHtml(

                "aprendiz.calidad@jer.com.co",

                "Nuevo RFC Registrado",

                mensaje
        );

        // =========================
        // LIMPIAR SESSION
        // =========================

        limpiarSession(session);

        return "redirect:/rfc/mis";
    }

    @GetMapping("/rfc/mis")
    public String misRFC(
            Model model) {

        model.addAttribute(
                "rfcs",
                rfcService.listar());

        return "rfc/mis_rfc";
    }

    @GetMapping("/rfc/pendientes")
    public String pendientes(
            Model model) {

        model.addAttribute(
                "rfcs",
                rfcRepository.findByEstado(
                        "PENDIENTE"));

        return "rfc/pendientes";
    }

    @GetMapping("/rfc/aprobar/{id}")
    public String aprobarRFC(
            @PathVariable Long id) {

        RFC rfc = buscarRFC(id);

        if (rfc != null) {

            rfc.setEstado("APROBADO");

            rfcRepository.save(rfc);

            // =========================
            // CORREO USUARIO
            // =========================

            emailService.enviarCorreoHtml(

                    rfc.getCorreo(),

                    "RFC APROBADO",

                    "Su RFC ha sido aprobado correctamente."
            );
        }

        return "redirect:/rfc/pendientes";
    }

    @GetMapping("/rfc/rechazar/{id}")
    public String rechazarRFC(
            @PathVariable Long id) {

        RFC rfc = buscarRFC(id);

        if (rfc != null) {

            rfc.setEstado("RECHAZADO");

            rfcRepository.save(rfc);

            // =========================
            // CORREO USUARIO
            // =========================

            emailService.enviarCorreoHtml(

                    rfc.getCorreo(),

                    "RFC RECHAZADO",

                    "Su RFC ha sido rechazado."
            );
        }

        return "redirect:/rfc/pendientes";
    }

    @GetMapping("/rfc/detalle/{id}")
    public String detalleRFC(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "rfc",
                buscarRFC(id));

        return "rfc/detalle";
    }

    @GetMapping("/rfc/eliminar/{id}")
    public String eliminarRFC(
            @PathVariable Long id) {

        rfcService.eliminar(id);

        return "redirect:/rfc/mis";
    }

    // =========================
    // METODOS PRIVADOS
    // =========================

    @SuppressWarnings("unchecked")
    private List<ProcesoAfectado>
    obtenerProcesosSession(
            HttpSession session) {

        List<ProcesoAfectado> procesos =

                (List<ProcesoAfectado>)
                session.getAttribute(
                        SESSION_PROCESOS);

        return procesos != null
                ? procesos
                : List.of();
    }

    @SuppressWarnings("unchecked")
    private List<ActivoAfectado>
    obtenerActivosSession(
            HttpSession session) {

        List<ActivoAfectado> activos =

                (List<ActivoAfectado>)
                session.getAttribute(
                        SESSION_ACTIVOS);

        return activos != null
                ? activos
                : List.of();
    }

    private RFC buscarRFC(Long id) {

        return rfcRepository.findById(id)
                .orElse(null);
    }

    private void limpiarSession(
            HttpSession session) {

        session.removeAttribute(
                SESSION_PROCESOS);

        session.removeAttribute(
                SESSION_ACTIVOS);
    }
}