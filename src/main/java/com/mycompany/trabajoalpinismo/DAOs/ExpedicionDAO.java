/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.DAOs;

import com.mycompany.trabajoalpinismo.models.Expedicion;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class ExpedicionDAO {

    private static ExpedicionDAO instancia;
    private final ArrayList<Expedicion> expediciones;

    private ExpedicionDAO() {
        expediciones = new ArrayList<>();
    }

    public static ExpedicionDAO getInstance() {
        if (instancia == null) {
            instancia = new ExpedicionDAO();
        }
        return instancia;
    }

    public void insertar(Expedicion expedicion) {
        expediciones.add(expedicion);
    }

    public Optional<Expedicion> buscarPorId(String id_expedicion) {
        return expediciones.stream()
                .filter(e -> e.getId_expedicion().equals(id_expedicion))
                .findFirst();
    }

    public List<Expedicion> listar() {
        return new ArrayList<>(expediciones);
    }

    public boolean actualizar(Expedicion expedicion) {
        for (int i = 0; i < expediciones.size(); i++) {
            if (expediciones.get(i).getId_expedicion().equals(expedicion.getId_expedicion())) {
                expediciones.set(i, expedicion);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPorId(String id_expedicion) {
        return expediciones.removeIf(e -> e.getId_expedicion().equals(id_expedicion));
    }
}
