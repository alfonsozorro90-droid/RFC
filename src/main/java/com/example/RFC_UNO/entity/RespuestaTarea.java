package com.example.RFC_UNO.entity;

import java.time.LocalDate;

import com.example.RFC_UNO.generic.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "respuestas_tarea")
public class RespuestaTarea extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tarea_id")
    private Tarea tarea;

    private String descripcionRespuesta;

    private String foto;

    private LocalDate fechaRespuesta;


    private String rutaImagen;

public String getRutaImagen() {
    return rutaImagen;
}

public void setRutaImagen(String rutaImagen) {
    this.rutaImagen = rutaImagen;
}

    public Tarea getTarea() {
        return tarea;
    }

    public void setTarea(Tarea tarea) {
        this.tarea = tarea;
    }

    public String getDescripcionRespuesta() {
        return descripcionRespuesta;
    }

    public void setDescripcionRespuesta(
            String descripcionRespuesta) {

        this.descripcionRespuesta = descripcionRespuesta;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public LocalDate getFechaRespuesta() {
        return fechaRespuesta;
    }

    public void setFechaRespuesta(
            LocalDate fechaRespuesta) {

        this.fechaRespuesta = fechaRespuesta;
    }
}