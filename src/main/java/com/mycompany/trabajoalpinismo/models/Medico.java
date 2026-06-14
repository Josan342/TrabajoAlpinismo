/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.models;

import com.mycompany.trabajoalpinismo.models.Enums.Especialidad;
import com.mycompany.trabajoalpinismo.models.Enums.EspecialidadMedica;
import com.mycompany.trabajoalpinismo.models.Enums.Genero;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import java.util.Date;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class Medico extends Trabajador {
    private String id_medico;
    private String medical_license_number;
    private EspecialidadMedica medical_speciality;

    public Medico(String id_trabajador, String id_medico, String medical_license_number, EspecialidadMedica medical_speciality, String num_seguridad_social, Date start_contract, Optional<Date> end_contract, Especialidad specility, String name, String lastname, Genero genero, String phone_numer, Integer age, Nivel level) {
        super(id_trabajador, num_seguridad_social, start_contract, end_contract, specility, name, lastname, genero, phone_numer, age, level);
        this.id_medico = id_medico;
        this.medical_license_number = medical_license_number;
        this.medical_speciality = medical_speciality;
    }

    public String getId_medico() {
        return id_medico;
    }

    public void setId_medico(String id_medico) {
        this.id_medico = id_medico;
    }

    public String getMedical_license_number() {
        return medical_license_number;
    }

    public void setMedical_license_number(String medical_license_number) {
        this.medical_license_number = medical_license_number;
    }

    public EspecialidadMedica getMedical_speciality() {
        return medical_speciality;
    }

    public void setMedical_speciality(EspecialidadMedica medical_speciality) {
        this.medical_speciality = medical_speciality;
    }

    @Override
    public String getIdentificador() {
        return id_medico;
    }

    @Override
    public String getIdEspecifico() {
        return id_medico;
    }

    @Override
    public String getTipoPersona() {
        return "Medico";
    }

    @Override
    public String getResumen() {
        return getName() + " " + getLastname() + " | Especialidad: " + medical_speciality;
    }

    @Override
    public String toString() {
        return getResumen();
    }
}
