/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.services;

import com.mycompany.trabajoalpinismo.DAOs.RutaDAO;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.models.Montaña;
import com.mycompany.trabajoalpinismo.models.Ruta;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class RutaService {

    private static RutaService instancia;
    private final RutaDAO rutaDAO;

    private RutaService() {
        rutaDAO = RutaDAO.getInstance();
    }

    public static RutaService getInstance() {
        if (instancia == null) {
            instancia = new RutaService();
        }
        return instancia;
    }

    public boolean crear(Ruta ruta) {
        if (ruta == null || ruta.getId_ruta() == null || ruta.getId_ruta().isBlank()) {
            return false;
        }
        if (rutaDAO.buscarPorId(ruta.getId_ruta()).isPresent()) {
            return false;
        }
        if (ruta.getId_montana() != null && !ruta.getId_montana().isBlank()
                && MontañaService.getInstance().obtenerPorId(ruta.getId_montana()).isEmpty()) {
            return false;
        }
        rutaDAO.insertar(ruta);
        return true;
    }

    public Optional<Ruta> obtenerPorId(String id_ruta) {
        if (id_ruta == null || id_ruta.isBlank()) {
            return Optional.empty();
        }
        return rutaDAO.buscarPorId(id_ruta);
    }

    public List<Ruta> listarPorMontana(String id_montana) {
        if (id_montana == null || id_montana.isBlank()) {
            return List.of();
        }
        return rutaDAO.listarPorMontana(id_montana);
    }

    public List<Ruta> listarPorDificultad(Nivel dificultad) {
        if (dificultad == null) {
            return List.of();
        }
        return rutaDAO.listarPorDificultad(dificultad);
    }

    public List<Ruta> listarPorMontanaYDificultad(String id_montana, Nivel dificultad) {
        if (id_montana == null || id_montana.isBlank() || dificultad == null) {
            return List.of();
        }
        return rutaDAO.listarPorMontanaYDificultad(id_montana, dificultad);
    }

    public Map<Nivel, List<Ruta>> listarAgrupadasPorDificultad() {
        Map<Nivel, List<Ruta>> agrupadas = new LinkedHashMap<>();
        for (Nivel nivel : Nivel.values()) {
            List<Ruta> rutas = listarPorDificultad(nivel);
            if (!rutas.isEmpty()) {
                agrupadas.put(nivel, rutas);
            }
        }
        return agrupadas;
    }

    public Map<String, List<Ruta>> listarAgrupadasPorMontana() {
        Map<String, List<Ruta>> agrupadas = new LinkedHashMap<>();
        for (Montaña montana : MontañaService.getInstance().listar()) {
            List<Ruta> rutas = listarPorMontana(montana.getId_montana());
            if (!rutas.isEmpty()) {
                agrupadas.put(montana.getId_montana(), rutas);
            }
        }
        return agrupadas;
    }

    public List<Ruta> listar() {
        return rutaDAO.listar();
    }

    public boolean actualizar(Ruta ruta) {
        if (ruta == null || ruta.getId_ruta() == null || ruta.getId_ruta().isBlank()) {
            return false;
        }
        if (rutaDAO.buscarPorId(ruta.getId_ruta()).isEmpty()) {
            return false;
        }
        if (ruta.getId_montana() != null && !ruta.getId_montana().isBlank()
                && MontañaService.getInstance().obtenerPorId(ruta.getId_montana()).isEmpty()) {
            return false;
        }
        return rutaDAO.actualizar(ruta);
    }

    public boolean eliminar(String id_ruta) {
        if (id_ruta == null || id_ruta.isBlank()) {
            return false;
        }
        return rutaDAO.eliminarPorId(id_ruta);
    }
}
