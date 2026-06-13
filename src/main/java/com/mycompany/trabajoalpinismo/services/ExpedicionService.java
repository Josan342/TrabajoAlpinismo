/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.services;

import com.mycompany.trabajoalpinismo.DAOs.ExpedicionDAO;
import com.mycompany.trabajoalpinismo.models.Expedicion;
import com.mycompany.trabajoalpinismo.models.Montaña;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 *
 * @author josei
 */
public class ExpedicionService {

    private static ExpedicionService instancia;
    private final ExpedicionDAO expedicionDAO;

    private ExpedicionService() {
        expedicionDAO = ExpedicionDAO.getInstance();
    }

    public static ExpedicionService getInstance() {
        if (instancia == null) {
            instancia = new ExpedicionService();
        }
        return instancia;
    }

    public boolean crear(Expedicion expedicion) {
        if (expedicion == null || expedicion.getId_expedicion() == null || expedicion.getId_expedicion().isBlank()) {
            return false;
        }
        if (expedicionDAO.buscarPorId(expedicion.getId_expedicion()).isPresent()) {
            return false;
        }
        if (!validarReferencias(expedicion)) {
            return false;
        }
        expedicionDAO.insertar(expedicion);
        return true;
    }

    public Optional<Expedicion> obtenerPorId(String id_expedicion) {
        if (id_expedicion == null || id_expedicion.isBlank()) {
            return Optional.empty();
        }
        return expedicionDAO.buscarPorId(id_expedicion);
    }

    public List<Expedicion> listarPorMontana(String id_montana) {
        if (id_montana == null || id_montana.isBlank()) {
            return List.of();
        }
        RutaService rutaService = RutaService.getInstance();
        return expedicionDAO.listar().stream()
                .filter(e -> rutaService.obtenerPorId(e.getId_ruta())
                        .map(r -> r.getId_montana().equals(id_montana))
                        .orElse(false))
                .collect(Collectors.toList());
    }

    public Map<String, List<Expedicion>> listarAgrupadasPorMontana() {
        Map<String, List<Expedicion>> agrupadas = new LinkedHashMap<>();
        for (Montaña montana : MontañaService.getInstance().listar()) {
            List<Expedicion> expediciones = listarPorMontana(montana.getId_montana());
            if (!expediciones.isEmpty()) {
                agrupadas.put(montana.getId_montana(), expediciones);
            }
        }
        return agrupadas;
    }

    public boolean asignarEmpleados(String id_expedicion, String id_guia, String id_medico) {
        if (id_expedicion == null || id_expedicion.isBlank()) {
            return false;
        }
        Optional<Expedicion> expedicionOpt = obtenerPorId(id_expedicion);
        if (expedicionOpt.isEmpty()) {
            return false;
        }
        TrabajadorService trabajadorService = TrabajadorService.getInstance();
        if (id_guia != null && !id_guia.isBlank() && trabajadorService.buscarGuiaPorId(id_guia).isEmpty()) {
            return false;
        }
        if (id_medico != null && !id_medico.isBlank() && trabajadorService.buscarMedicoPorId(id_medico).isEmpty()) {
            return false;
        }
        Expedicion expedicion = expedicionOpt.get();
        if (id_guia != null && !id_guia.isBlank()) {
            expedicion.setId_guia(id_guia);
        }
        if (id_medico != null && !id_medico.isBlank()) {
            expedicion.setId_medico(id_medico);
        }
        return expedicionDAO.actualizar(expedicion);
    }

    public List<Expedicion> listar() {
        return expedicionDAO.listar();
    }

    public boolean actualizar(Expedicion expedicion) {
        if (expedicion == null || expedicion.getId_expedicion() == null || expedicion.getId_expedicion().isBlank()) {
            return false;
        }
        if (expedicionDAO.buscarPorId(expedicion.getId_expedicion()).isEmpty()) {
            return false;
        }
        if (!validarReferencias(expedicion)) {
            return false;
        }
        return expedicionDAO.actualizar(expedicion);
    }

    public boolean eliminar(String id_expedicion) {
        if (id_expedicion == null || id_expedicion.isBlank()) {
            return false;
        }
        return expedicionDAO.eliminarPorId(id_expedicion);
    }

    private boolean validarReferencias(Expedicion expedicion) {
        if (expedicion.getId_ruta() != null && !expedicion.getId_ruta().isBlank()
                && RutaService.getInstance().obtenerPorId(expedicion.getId_ruta()).isEmpty()) {
            return false;
        }
        TrabajadorService trabajadorService = TrabajadorService.getInstance();
        if (expedicion.getId_guia() != null && !expedicion.getId_guia().isBlank()
                && trabajadorService.buscarGuiaPorId(expedicion.getId_guia()).isEmpty()) {
            return false;
        }
        if (expedicion.getId_medico() != null && !expedicion.getId_medico().isBlank()
                && trabajadorService.buscarMedicoPorId(expedicion.getId_medico()).isEmpty()) {
            return false;
        }
        return true;
    }
}
