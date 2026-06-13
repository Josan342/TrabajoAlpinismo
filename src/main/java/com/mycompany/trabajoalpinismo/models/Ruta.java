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
public class Ruta {
    private String id_ruta;
    private String name;
    private Nivel dificultad;
    private String id_montana;

    public Ruta(String id_ruta, String name, Nivel dificultad, String id_montana) {
        this.id_ruta = id_ruta;
        this.name = name;
        this.dificultad = dificultad;
        this.id_montana = id_montana;
    }

    public String getId_ruta() {
        return id_ruta;
    }

    public void setId_ruta(String id_ruta) {
        this.id_ruta = id_ruta;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Nivel getDificultad() {
        return dificultad;
    }

    public void setDificultad(Nivel dificultad) {
        this.dificultad = dificultad;
    }

    public String getId_montana() {
        return id_montana;
    }

    public void setId_montana(String id_montana) {
        this.id_montana = id_montana;
    }

    @Override
    public String toString() {
        return "Ruta{" + "id_ruta=" + id_ruta + ", name=" + name + ", dificultad=" + dificultad + ", id_montana=" + id_montana + '}';
    }
}
