package com.example.RFC_UNO.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.RFC_UNO.entity.Area;
import com.example.RFC_UNO.entity.TipoCambio;
import com.example.RFC_UNO.repository.AreaRepository;
import com.example.RFC_UNO.repository.TipoCambioRepository;
import com.example.RFC_UNO.entity.TipoActivo;
import com.example.RFC_UNO.repository.TipoActivoRepository;
import com.example.RFC_UNO.entity.TipoTarea;
import com.example.RFC_UNO.repository.TipoTareaRepository;
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(
            AreaRepository areaRepository,
            TipoCambioRepository tipoCambioRepository,
            TipoActivoRepository tipoActivoRepository,
            TipoTareaRepository tipoTareaRepository) {

        return args -> {

            // AREAS

            if (areaRepository.count() == 0) {

                String[] areas = {
                        "Auditoría",
                        "Tesorería",
                        "Administrativa",
                        "SST",
                        "Calidad",
                        "Gestión documental",
                        "Operaciones",
                        "Servicio al cliente",
                        "Comercial",
                        "Mercadeo",
                        "Gerencia",
                        "SARLAFT",
                        "Comunicaciones",
                        "Sistemas",
                        "Jurídica",
                        "Gestión Humana"
                };

                for (String nombre : areas) {

                    Area area = new Area();
                    area.setNombre(nombre);

                    areaRepository.save(area);
                }
            }

            // TIPOS CAMBIO

            if (tipoCambioRepository.count() == 0) {

                String[] tipos = {
                        "Normal",
                        "Estandar",
                        "Emergencia"
                };

                for (String nombre : tipos) {

                    TipoCambio tipo = new TipoCambio();
                    tipo.setNombre(nombre);

                    tipoCambioRepository.save(tipo);
                }
            }
            // TIPOS ACTIVOS

            // TIPOS TAREA

if (tipoTareaRepository.count() == 0) {

    String[] tiposTarea = {

            "Instalación",
            "Mantenimiento",
            "Soporte",
            "Actualización",
            "Revisión",
            "Configuración",
            "Capacitación",
            "Implementación",
            "Auditoría",
            "Corrección"

    };

    for (String nombre : tiposTarea) {

        TipoTarea tipoTarea =
                new TipoTarea();

        tipoTarea.setNombre(nombre);

        tipoTareaRepository.save(tipoTarea);
    }
}

if (tipoActivoRepository.count() == 0) {

    String[] tiposActivos = {
            "Información",
            "Hardware",
            "Software",
            "Servicios",
            "Recursos Humanos",
            "Instalaciones",
            "Redes",
            "Medios de almacenamiento",
            "Infraestructura",
            "Físico",
            "Digital"
    };

    for (String nombre : tiposActivos) {

        TipoActivo tipoActivo =
                new TipoActivo();

        tipoActivo.setNombre(nombre);

        tipoActivoRepository.save(tipoActivo);
    }
}
        };
    }
}