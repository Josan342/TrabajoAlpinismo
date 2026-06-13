/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.services;

import com.mycompany.trabajoalpinismo.DAOs.TrabajadorDAO;
import com.mycompany.trabajoalpinismo.models.Guia;
import com.mycompany.trabajoalpinismo.models.Medico;
import com.mycompany.trabajoalpinismo.models.Trabajador;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 *
 * @author josei
 */
public class TrabajadorService {

    private static TrabajadorService instancia;
    private final TrabajadorDAO trabajadorDAO;

    private TrabajadorService() {
        trabajadorDAO = TrabajadorDAO.getInstance();
    }

    public static TrabajadorService getInstance() {
        if (instancia == null) {
            instancia = new TrabajadorService();
        }
        return instancia;
    }

    public boolean crear(Trabajador trabajador) {
        if (trabajador == null || trabajador.getId_trabajador() == null || trabajador.getId_trabajador().isBlank()) {
            return false;
        }
        if (trabajadorDAO.buscarPorId(trabajador.getId_trabajador()).isPresent()) {
            return false;
        }
        trabajadorDAO.insertar(trabajador);
        return true;
    }

    public Optional<Trabajador> obtenerPorId(String id_trabajador) {
        if (id_trabajador == null || id_trabajador.isBlank()) {
            return Optional.empty();
        }
        return trabajadorDAO.buscarPorId(id_trabajador);
    }

    public Optional<Guia> buscarGuiaPorId(String id_guia) {
        if (id_guia == null || id_guia.isBlank()) {
            return Optional.empty();
        }
        return trabajadorDAO.listar().stream()
                .filter(t -> t instanceof Guia)
                .map(t -> (Guia) t)
                .filter(g -> g.getId_guia().equals(id_guia))
                .findFirst();
    }

    public Optional<Medico> buscarMedicoPorId(String id_medico) {
        if (id_medico == null || id_medico.isBlank()) {
            return Optional.empty();
        }
        return trabajadorDAO.listar().stream()
                .filter(t -> t instanceof Medico)
                .map(t -> (Medico) t)
                .filter(m -> m.getId_medico().equals(id_medico))
                .findFirst();
    }

    public List<Guia> listarGuias() {
        return trabajadorDAO.listar().stream()
                .filter(t -> t instanceof Guia)
                .map(t -> (Guia) t)
                .collect(Collectors.toList());
    }

    public List<Medico> listarMedicos() {
        return trabajadorDAO.listar().stream()
                .filter(t -> t instanceof Medico)
                .map(t -> (Medico) t)
                .collect(Collectors.toList());
    }

    public List<Trabajador> listar() {
        return trabajadorDAO.listar();
    }

    public boolean actualizar(Trabajador trabajador) {
        if (trabajador == null || trabajador.getId_trabajador() == null || trabajador.getId_trabajador().isBlank()) {
            return false;
        }
        if (trabajadorDAO.buscarPorId(trabajador.getId_trabajador()).isEmpty()) {
            return false;
        }
        return trabajadorDAO.actualizar(trabajador);
    }

    public boolean eliminar(String id_trabajador) {
        if (id_trabajador == null || id_trabajador.isBlank()) {
            return false;
        }
        return trabajadorDAO.eliminarPorId(id_trabajador);
    }
}
