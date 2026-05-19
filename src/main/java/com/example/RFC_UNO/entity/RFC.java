package com.example.RFC_UNO.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.example.RFC_UNO.generic.BaseEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "rfc")
public class RFC extends BaseEntity {

    @ManyToOne(
            targetEntity = Area.class,
            fetch = FetchType.LAZY)
    
    @JoinColumn(
            name = "area_id",
            insertable = false,
            updatable = false)

    private Area area;

    @Column(name = "area_id")
    private Long areaId;

    @ManyToOne(
            targetEntity = TipoCambio.class,
            fetch = FetchType.LAZY)

    @JoinColumn(name = "tipo_cambio_id")
    private TipoCambio tipoCambio;

    // =========================
    // NUEVO CAMPO CORREO
    // =========================

    @Column(nullable = false)
    private String correo;

    // =========================

    @Column(
            columnDefinition = "TEXT",
            length = 1000)

    private String descripcion;

    @Column(
            columnDefinition = "TEXT",
            length = 1000)

    private String justificacion;

    @Column(nullable = false)
    private String estado;

    private LocalDateTime fechaSolicitud;

    @OneToMany(
            mappedBy = "rfc",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)

    private List<ProcesoAfectado> procesos;

    @OneToMany(
            mappedBy = "rfc",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)

    private List<ActivoAfectado> activos;

    @PrePersist
    public void prePersist() {

        this.fechaSolicitud =
                LocalDateTime.now();
    }

    // =========================
    // GETTERS Y SETTERS
    // =========================

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public TipoCambio getTipoCambio() {
        return tipoCambio;
    }

    public void setTipoCambio(
            TipoCambio tipoCambio) {

        this.tipoCambio = tipoCambio;
    }

    // =========================
    // CORREO
    // =========================

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // =========================

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(
            String descripcion) {

        this.descripcion = descripcion;
    }

    public String getJustificacion() {
        return justificacion;
    }

    public void setJustificacion(
            String justificacion) {

        this.justificacion = justificacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(
            LocalDateTime fechaSolicitud) {

        this.fechaSolicitud = fechaSolicitud;
    }

    public List<ProcesoAfectado> getProcesos() {
        return procesos;
    }

    public void setProcesos(
            List<ProcesoAfectado> procesos) {

        this.procesos = procesos;
    }

    public List<ActivoAfectado> getActivos() {
        return activos;
    }

    public void setActivos(
            List<ActivoAfectado> activos) {

        this.activos = activos;
    }
}