package com.example.RFC_UNO.entity;

import com.example.RFC_UNO.generic.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "activos_afectados")
public class ActivoAfectado extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_activo_id")
    private TipoActivo tipoActivo;

    private String activo;

    @Column(columnDefinition = "TEXT")
    private String detalleAfectacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rfc_id")
    private RFC rfc;

    public TipoActivo getTipoActivo() {
        return tipoActivo;
    }

    public void setTipoActivo(TipoActivo tipoActivo) {
        this.tipoActivo = tipoActivo;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    public String getDetalleAfectacion() {
        return detalleAfectacion;
    }

    public void setDetalleAfectacion(String detalleAfectacion) {
        this.detalleAfectacion = detalleAfectacion;
    }

    public RFC getRfc() {
        return rfc;
    }

    public void setRfc(RFC rfc) {
        this.rfc = rfc;
    }
}