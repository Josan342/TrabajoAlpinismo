/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.models;

import com.mycompany.trabajoalpinismo.models.Enums.Especialidad;
import com.mycompany.trabajoalpinismo.models.Enums.Genero;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import java.util.Date;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class Guia extends Trabajador {
    private String id_guia;
    private String titulacion;
    private boolean teacher;

    public Guia(String id_trabajador, String id_guia, String titulacion, String num_seguridad_social, Date start_contract, Optional<Date> end_contract, Especialidad specility, String name, String lastname, Genero genero, String phone_numer, Integer age, Nivel level) {
        super(id_trabajador, num_seguridad_social, start_contract, end_contract, specility, name, lastname, genero, phone_numer, age, level);
        this.id_guia = id_guia;
        this.titulacion = titulacion;
    }

    public String getId_guia() {
        return id_guia;
    }

    public void setId_guia(String id_guia) {
        this.id_guia = id_guia;
    }

    public String getTitulacion() {
        return titulacion;
    }

    public void setTitulacion(String titulacion) {
        this.titulacion = titulacion;
    }

    public boolean isTeacher() {
        return teacher;
    }

    public void setTeacher(boolean teacher) {
        this.teacher = teacher;
    }

    @Override
    public String getIdentificador() {
        return id_guia;
    }

    @Override
    public String getIdEspecifico() {
        return id_guia;
    }

    @Override
    public String getTipoPersona() {
        return "Guia";
    }

    @Override
    public String getResumen() {
        return getName() + " " + getLastname() + " | Titulacion: " + titulacion;
    }

    @Override
    public String toString() {
        return getResumen();
    }
}
