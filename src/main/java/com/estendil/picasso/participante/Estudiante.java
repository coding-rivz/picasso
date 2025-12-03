package com.estendil.picasso.participante;

import jakarta.persistence.*;

@Entity
@Table(name = "estudiantes")
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Enumerated(EnumType.STRING)
    private TipoParticipacion tipoParticipacion;

    private double calificacionTotal = 0.0;

    public Estudiante() {
    }

    public Estudiante(Long id, String nombre, TipoParticipacion tipoParticipacion, double calificacionTotal) {
        this.id = id;
        this.nombre = nombre;
        this.tipoParticipacion = tipoParticipacion;
        this.calificacionTotal = calificacionTotal;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoParticipacion getTipoParticipacion() {
        return tipoParticipacion;
    }

    public void setTipoParticipacion(TipoParticipacion tipoParticipacion) {
        this.tipoParticipacion = tipoParticipacion;
    }

    public double getCalificacionTotal() {
        return calificacionTotal;
    }

    public void setCalificacionTotal(double calificacionTotal) {
        this.calificacionTotal = calificacionTotal;
    }
}
