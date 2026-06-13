/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.DAOs;

import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.models.Ruta;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 *
 * @author josei
 */
public class RutaDAO {

    private static RutaDAO instancia;
    private final ArrayList<Ruta> rutas;

    private RutaDAO() {
        rutas = new ArrayList<>();
    }

    public static RutaDAO getInstance() {
        if (instancia == null) {
            instancia = new RutaDAO();
        }
        return instancia;
    }

    public void insertar(Ruta ruta) {
        rutas.add(ruta);
    }

    public Optional<Ruta> buscarPorId(String id_ruta) {
        return rutas.stream()
                .filter(r -> r.getId_ruta().equals(id_ruta))
                .findFirst();
    }

    public List<Ruta> listarPorMontana(String id_montana) {
        return rutas.stream()
                .filter(r -> r.getId_montana().equals(id_montana))
                .collect(Collectors.toList());
    }

    public List<Ruta> listarPorDificultad(Nivel dificultad) {
        return rutas.stream()
                .filter(r -> r.getDificultad() == dificultad)
                .collect(Collectors.toList());
    }

    public List<Ruta> listarPorMontanaYDificultad(String id_montana, Nivel dificultad) {
        return rutas.stream()
                .filter(r -> r.getId_montana().equals(id_montana)
                        && r.getDificultad() == dificultad)
                .collect(Collectors.toList());
    }

    public List<Ruta> listar() {
        return new ArrayList<>(rutas);
    }

    public boolean actualizar(Ruta ruta) {
        for (int i = 0; i < rutas.size(); i++) {
            if (rutas.get(i).getId_ruta().equals(ruta.getId_ruta())) {
                rutas.set(i, ruta);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPorId(String id_ruta) {
        return rutas.removeIf(r -> r.getId_ruta().equals(id_ruta));
    }
}
