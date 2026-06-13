/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.models;

/**
 *
 * @author josei
 */
public class Montaña {
    private String id_montana;
    private String name;
    private Float heithg;
    private Integer num_picos;

    public Montaña(String id_montana, String name, Float heithg, Integer num_picos) {
        this.id_montana = id_montana;
        this.name = name;
        this.heithg = heithg;
        this.num_picos = num_picos;
    }

    public String getId_montana() {
        return id_montana;
    }

    public void setId_montana(String id_montana) {
        this.id_montana = id_montana;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Float getHeithg() {
        return heithg;
    }

    public void setHeithg(Float heithg) {
        this.heithg = heithg;
    }

    public Integer getNum_picos() {
        return num_picos;
    }

    public void setNum_picos(Integer num_picos) {
        this.num_picos = num_picos;
    }
    
    
}
