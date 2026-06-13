/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.DAOs;

import com.mycompany.trabajoalpinismo.models.Trabajador;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class TrabajadorDAO {

    private static TrabajadorDAO instancia;
    private final ArrayList<Trabajador> trabajadores;

    private TrabajadorDAO() {
        trabajadores = new ArrayList<>();
    }

    public static TrabajadorDAO getInstance() {
        if (instancia == null) {
            instancia = new TrabajadorDAO();
        }
        return instancia;
    }

    public void insertar(Trabajador trabajador) {
        trabajadores.add(trabajador);
    }

    public Optional<Trabajador> buscarPorId(String id_trabajador) {
        return trabajadores.stream()
                .filter(t -> t.getId_trabajador().equals(id_trabajador))
                .findFirst();
    }

    public List<Trabajador> listar() {
        return new ArrayList<>(trabajadores);
    }

    public boolean actualizar(Trabajador trabajador) {
        for (int i = 0; i < trabajadores.size(); i++) {
            if (trabajadores.get(i).getId_trabajador().equals(trabajador.getId_trabajador())) {
                trabajadores.set(i, trabajador);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPorId(String id_trabajador) {
        return trabajadores.removeIf(t -> t.getId_trabajador().equals(id_trabajador));
    }
}
