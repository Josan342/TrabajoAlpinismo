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
public abstract class Persona {
    private String name;
    private String lastname;
    private Genero genero;
    private String phone_numer;
    private Integer age;
    private Nivel level;

    public Persona(String name, String lastname, Genero genero, String phone_numer, Integer age, Nivel level) {
        this.name = name;
        this.lastname = lastname;
        this.genero = genero;
        this.phone_numer = phone_numer;
        this.age = age;
        this.level = level;
    }

    @Override
    public String toString() {
        return "Persona{" + "name=" + name + ", lastname=" + lastname + ", genero=" + genero + ", phone_numer=" + phone_numer + ", age=" + age + ", level=" + level + '}';
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the lastname
     */
    public String getLastname() {
        return lastname;
    }

    /**
     * @param lastname the lastname to set
     */
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    /**
     * @return the genero
     */
    public Genero getGenero() {
        return genero;
    }

    /**
     * @param genero the genero to set
     */
    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    /**
     * @return the phone_numer
     */
    public String getPhone_numer() {
        return phone_numer;
    }

    /**
     * @param phone_numer the phone_numer to set
     */
    public void setPhone_numer(String phone_numer) {
        this.phone_numer = phone_numer;
    }

    /**
     * @return the age
     */
    public Integer getAge() {
        return age;
    }

    /**
     * @param age the age to set
     */
    public void setAge(Integer age) {
        this.age = age;
    }

    /**
     * @return the level
     */
    public Nivel getLevel() {
        return level;
    }

    /**
     * @param level the level to set
     */
    public void setLevel(Nivel level) {
        this.level = level;
    }

    public abstract String getIdentificador();

    public abstract String getTipoPersona();

    public abstract String getResumen();
}
