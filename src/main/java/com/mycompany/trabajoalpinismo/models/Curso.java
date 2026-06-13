/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.models;

import com.mycompany.trabajoalpinismo.models.Enums.Nivel;

/**
 *
 * @author josei
 */
public class Curso {
    private String id_curso;
    private String name;
    private Integer duracion;
    private Nivel dificultad;
    private String id_guia;

    public Curso(String id_curso, String name, Integer duracion, Nivel dificultad, String id_guia) {
        this.id_curso = id_curso;
        this.name = name;
        this.duracion = duracion;
        this.dificultad = dificultad;
        this.id_guia = id_guia;
    }

    public String getId_curso() {
        return id_curso;
    }

    public void setId_curso(String id_curso) {
        this.id_curso = id_curso;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public Nivel getDificultad() {
        return dificultad;
    }

    public void setDificultad(Nivel dificultad) {
        this.dificultad = dificultad;
    }

    public String getId_guia() {
        return id_guia;
    }

    public void setId_guia(String id_guia) {
        this.id_guia = id_guia;
    }

    @Override
    public String toString() {
        return "Curso{" + "id_curso=" + id_curso + ", name=" + name + ", duracion=" + duracion + ", dificultad=" + dificultad + ", id_guia=" + id_guia + '}';
    }
}
