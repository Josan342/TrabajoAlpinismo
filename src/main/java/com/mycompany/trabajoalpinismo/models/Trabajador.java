/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.models;

import com.mycompany.trabajoalpinismo.models.Enums.Genero;
import com.mycompany.trabajoalpinismo.models.Enums.Especialidad;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import java.util.Date;
import java.util.Optional;

/**
 *
 * @author josei
 */
public abstract class Trabajador extends Persona {
    private String id_trabajador;
    private String num_seguridad_social;
    private Date start_contract;
    private Optional<Date> end_contract;
    private Especialidad specility;

    public Trabajador(String name, String lastname, Genero genero, String phone_numer, Integer age, Nivel level) {
        super(name, lastname, genero, phone_numer, age, level);
    }

    public Trabajador(String id_trabajador, String num_seguridad_social, Date start_contract, Optional<Date> end_contract, Especialidad specility, String name, String lastname, Genero genero, String phone_numer, Integer age, Nivel level) {
        super(name, lastname, genero, phone_numer, age, level);
        this.id_trabajador = id_trabajador;
        this.num_seguridad_social = num_seguridad_social;
        this.start_contract = start_contract;
        this.end_contract = end_contract;
        this.specility = specility;
    }

    public String getId_trabajador() {
        return id_trabajador;
    }

    public void setId_trabajador(String id_trabajador) {
        this.id_trabajador = id_trabajador;
    }

    public String getNum_seguridad_social() {
        return num_seguridad_social;
    }

    public void setNum_seguridad_social(String num_seguridad_social) {
        this.num_seguridad_social = num_seguridad_social;
    }

    public Date getStart_contract() {
        return start_contract;
    }

    public void setStart_contract(Date start_contract) {
        this.start_contract = start_contract;
    }

    public Optional<Date> getEnd_contract() {
        return end_contract;
    }

    public void setEnd_contract(Optional<Date> end_contract) {
        this.end_contract = end_contract;
    }

    public Especialidad getSpecility() {
        return specility;
    }

    public void setSpecility(Especialidad specility) {
        this.specility = specility;
    }

    public abstract String getIdEspecifico();
}
