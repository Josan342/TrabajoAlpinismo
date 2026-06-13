/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.services;

import com.mycompany.trabajoalpinismo.DAOs.MontañaDAO;
import com.mycompany.trabajoalpinismo.models.Montaña;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class MontañaService {

    private static MontañaService instancia;
    private final MontañaDAO montanaDAO;

    private MontañaService() {
        montanaDAO = MontañaDAO.getInstance();
    }

    public static MontañaService getInstance() {
        if (instancia == null) {
            instancia = new MontañaService();
        }
        return instancia;
    }

    public boolean crear(Montaña montana) {
        if (montana == null || montana.getId_montana() == null || montana.getId_montana().isBlank()) {
            return false;
        }
        if (montanaDAO.buscarPorId(montana.getId_montana()).isPresent()) {
            return false;
        }
        montanaDAO.insertar(montana);
        return true;
    }

    public Optional<Montaña> obtenerPorId(String id_montana) {
        if (id_montana == null || id_montana.isBlank()) {
            return Optional.empty();
        }
        return montanaDAO.buscarPorId(id_montana);
    }

    public List<Montaña> listar() {
        return montanaDAO.listar();
    }

    public boolean actualizar(Montaña montana) {
        if (montana == null || montana.getId_montana() == null || montana.getId_montana().isBlank()) {
            return false;
        }
        if (montanaDAO.buscarPorId(montana.getId_montana()).isEmpty()) {
            return false;
        }
        return montanaDAO.actualizar(montana);
    }

    public boolean eliminar(String id_montana) {
        if (id_montana == null || id_montana.isBlank()) {
            return false;
        }
        return montanaDAO.eliminarPorId(id_montana);
    }
}
