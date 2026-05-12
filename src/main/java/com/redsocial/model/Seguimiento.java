package com.redsocial.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "seguimientos")
public class Seguimiento {

    @EmbeddedId
    private SeguimientoId id;

    @ManyToOne
    @MapsId("seguidorId")
    @JoinColumn(name = "seguidor_id")
    private Usuario seguidor;

    @ManyToOne
    @MapsId("seguidoId")
    @JoinColumn(name = "seguido_id")
    private Usuario seguido;

    @Column
    private LocalDateTime fecha = LocalDateTime.now();

    //Getters y Setters


    public SeguimientoId getId() {
        return id;
    }

    public void setId(SeguimientoId id) {
        this.id = id;
    }

    public Usuario getSeguidor() {
        return seguidor;
    }

    public void setSeguidor(Usuario seguidor) {
        this.seguidor = seguidor;
    }

    public Usuario getSeguido() {
        return seguido;
    }

    public void setSeguido(Usuario seguido) {
        this.seguido = seguido;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
