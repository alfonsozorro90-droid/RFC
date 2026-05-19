package com.example.RFC_UNO.service.impl;

import org.springframework.stereotype.Service;

import com.example.RFC_UNO.entity.RFC;
import com.example.RFC_UNO.service.EmailTemplateService;

@Service
public class EmailTemplateServiceImpl
        implements EmailTemplateService {

    @Override
    public String generarCorreoNuevoRFC(RFC rfc) {

        return """

        <html>

        <body style='font-family:Arial;
                    background:#f4f6f9;
                    padding:30px;'>

        <div style='max-width:700px;
                    margin:auto;
                    background:white;
                    padding:35px;
                    border-radius:18px;'>

            <h1 style='color:#2563eb;'>

                Nuevo RFC Registrado

            </h1>

            <p>

                Se ha registrado un nuevo RFC.

            </p>

            <hr>

            <p>
                <strong>Área:</strong>
                %s
            </p>

            <p>
                <strong>Tipo Cambio:</strong>
                %s
            </p>

            <p>
                <strong>Estado:</strong>
                %s
            </p>

            <p>
                <strong>Correo:</strong>
                %s
            </p>

            <p>
                <strong>Descripción:</strong>
                %s
            </p>

            <p>
                <strong>Justificación:</strong>
                %s
            </p>

        </div>

        </body>

        </html>

        """.formatted(

                rfc.getArea().getNombre(),

                rfc.getTipoCambio().getNombre(),

                rfc.getEstado(),

                rfc.getCorreo(),

                rfc.getDescripcion(),

                rfc.getJustificacion()
        );
    }

    @Override
    public String generarCorreoAprobado(RFC rfc) {

        return """

        <h1 style='color:green;'>
            RFC APROBADO
        </h1>

        <p>
            Su RFC fue aprobado correctamente.
        </p>

        """;
    }

    @Override
    public String generarCorreoRechazado(RFC rfc) {

        return """

        <h1 style='color:red;'>
            RFC RECHAZADO
        </h1>

        <p>
            Su RFC fue rechazado.
        </p>

        """;
    }
}