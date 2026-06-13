/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.models;

/**
 *
 * @author josei
 */
public class Participacion {
    private String id_expedicion;
    private String id_cliente;
    private boolean cima_completada;
    private String fecha_inscripcion;
    private boolean asistencia;

    public Participacion(String id_expedicion, String id_cliente) {
        this(id_expedicion, id_cliente, false, null, false);
    }

    public Participacion(String id_expedicion, String id_cliente, boolean cima_completada, String fecha_inscripcion, boolean asistencia) {
        this.id_expedicion = id_expedicion;
        this.id_cliente = id_cliente;
        this.cima_completada = cima_completada;
        this.fecha_inscripcion = fecha_inscripcion;
        this.asistencia = asistencia;
    }

    public String getId_expedicion() {
        return id_expedicion;
    }

    public void setId_expedicion(String id_expedicion) {
        this.id_expedicion = id_expedicion;
    }

    public String getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(String id_cliente) {
        this.id_cliente = id_cliente;
    }

    public boolean isCima_completada() {
        return cima_completada;
    }

    public void setCima_completada(boolean cima_completada) {
        this.cima_completada = cima_completada;
    }

    public String getFecha_inscripcion() {
        return fecha_inscripcion;
    }

    public void setFecha_inscripcion(String fecha_inscripcion) {
        this.fecha_inscripcion = fecha_inscripcion;
    }

    public boolean isAsistencia() {
        return asistencia;
    }

    public void setAsistencia(boolean asistencia) {
        this.asistencia = asistencia;
    }

    @Override
    public String toString() {
        return "Participacion{" + "id_expedicion=" + id_expedicion + ", id_cliente=" + id_cliente
                + ", cima_completada=" + cima_completada + ", fecha_inscripcion=" + fecha_inscripcion
                + ", asistencia=" + asistencia + '}';
    }
}
