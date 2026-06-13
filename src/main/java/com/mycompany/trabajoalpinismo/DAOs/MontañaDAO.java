/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.DAOs;

import com.mycompany.trabajoalpinismo.models.Montaña;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class MontañaDAO {

    private static MontañaDAO instancia;
    private final ArrayList<Montaña> montanas;

    private MontañaDAO() {
        montanas = new ArrayList<>();
    }

    public static MontañaDAO getInstance() {
        if (instancia == null) {
            instancia = new MontañaDAO();
        }
        return instancia;
    }

    public void insertar(Montaña montana) {
        montanas.add(montana);
    }

    public Optional<Montaña> buscarPorId(String id_montana) {
        return montanas.stream()
                .filter(m -> m.getId_montana().equals(id_montana))
                .findFirst();
    }

    public List<Montaña> listar() {
        return new ArrayList<>(montanas);
    }

    public boolean actualizar(Montaña montana) {
        for (int i = 0; i < montanas.size(); i++) {
            if (montanas.get(i).getId_montana().equals(montana.getId_montana())) {
                montanas.set(i, montana);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPorId(String id_montana) {
        return montanas.removeIf(m -> m.getId_montana().equals(id_montana));
    }
}
