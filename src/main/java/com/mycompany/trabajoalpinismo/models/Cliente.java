/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.models;

import com.mycompany.trabajoalpinismo.models.Enums.Genero;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;

/**
 *
 * @author josei
 */
public class Cliente extends Persona {
    private String id_cliente;

    public Cliente(String id_cliente, String name, String lastname, Genero genero, String phone_numer, Integer age, Nivel level) {
        super(name, lastname, genero, phone_numer, age, level);
        this.id_cliente = id_cliente;
    }

    public String getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(String id_cliente) {
        this.id_cliente = id_cliente;
    }

    @Override
    public String getIdentificador() {
        return id_cliente;
    }

    @Override
    public String getTipoPersona() {
        return "Cliente";
    }

    @Override
    public String getResumen() {
        return getName() + " " + getLastname() + " | Nivel: " + getLevel();
    }

    @Override
    public String toString() {
        return getResumen();
    }
}
