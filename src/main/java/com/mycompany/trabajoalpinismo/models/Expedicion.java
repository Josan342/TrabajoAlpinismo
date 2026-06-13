/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.models;

import java.util.Date;

/**
 *
 * @author josei
 */
public class Expedicion {
    private String id_expedicion;
    private Date fecha_inicio;
    private Date fecha_fin;
    private String id_ruta;
    private String id_guia;
    private String id_medico;

    public Expedicion(String id_expedicion, Date fecha_inicio, Date fecha_fin, String id_ruta, String id_guia, String id_medico) {
        this.id_expedicion = id_expedicion;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.id_ruta = id_ruta;
        this.id_guia = id_guia;
        this.id_medico = id_medico;
    }

    public String getId_expedicion() {
        return id_expedicion;
    }

    public void setId_expedicion(String id_expedicion) {
        this.id_expedicion = id_expedicion;
    }

    public Date getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(Date fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public Date getFecha_fin() {
        return fecha_fin;
    }

    public void setFecha_fin(Date fecha_fin) {
        this.fecha_fin = fecha_fin;
    }

    public String getId_ruta() {
        return id_ruta;
    }

    public void setId_ruta(String id_ruta) {
        this.id_ruta = id_ruta;
    }

    public String getId_guia() {
        return id_guia;
    }

    public void setId_guia(String id_guia) {
        this.id_guia = id_guia;
    }

    public String getId_medico() {
        return id_medico;
    }

    public void setId_medico(String id_medico) {
        this.id_medico = id_medico;
    }

    @Override
    public String toString() {
        return "Expedicion{" + "id_expedicion=" + id_expedicion + ", fecha_inicio=" + fecha_inicio + ", fecha_fin=" + fecha_fin + ", id_ruta=" + id_ruta + ", id_guia=" + id_guia + ", id_medico=" + id_medico + '}';
    }
}
