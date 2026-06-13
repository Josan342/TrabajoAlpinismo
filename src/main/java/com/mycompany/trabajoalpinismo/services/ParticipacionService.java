/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.services;

import com.mycompany.trabajoalpinismo.DAOs.ParticipacionDAO;
import com.mycompany.trabajoalpinismo.models.Cliente;
import com.mycompany.trabajoalpinismo.models.Participacion;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.time.LocalDate;

/**
 *
 * @author josei
 */
public class ParticipacionService {

    private static ParticipacionService instancia;
    private final ParticipacionDAO participacionDAO;

    private ParticipacionService() {
        participacionDAO = ParticipacionDAO.getInstance();
    }

    public static ParticipacionService getInstance() {
        if (instancia == null) {
            instancia = new ParticipacionService();
        }
        return instancia;
    }

    public boolean crear(Participacion participacion) {
        if (participacion == null
                || participacion.getId_expedicion() == null || participacion.getId_expedicion().isBlank()
                || participacion.getId_cliente() == null || participacion.getId_cliente().isBlank()) {
            return false;
        }
        if (participacionDAO.buscar(participacion.getId_expedicion(), participacion.getId_cliente()).isPresent()) {
            return false;
        }
        if (ExpedicionService.getInstance().obtenerPorId(participacion.getId_expedicion()).isEmpty()) {
            return false;
        }
        if (ClienteService.getInstance().obtenerPorId(participacion.getId_cliente()).isEmpty()) {
            return false;
        }
        if (participacion.getFecha_inscripcion() == null || participacion.getFecha_inscripcion().isBlank()) {
            participacion.setFecha_inscripcion(LocalDate.now().toString());
        }
        participacionDAO.insertar(participacion);
        return true;
    }

    public Optional<Participacion> obtener(String id_expedicion, String id_cliente) {
        if (id_expedicion == null || id_expedicion.isBlank() || id_cliente == null || id_cliente.isBlank()) {
            return Optional.empty();
        }
        return participacionDAO.buscar(id_expedicion, id_cliente);
    }

    public List<Participacion> listarPorExpedicion(String id_expedicion) {
        if (id_expedicion == null || id_expedicion.isBlank()) {
            return List.of();
        }
        return participacionDAO.listarPorExpedicion(id_expedicion);
    }

    public List<Participacion> listarPorCliente(String id_cliente) {
        if (id_cliente == null || id_cliente.isBlank()) {
            return List.of();
        }
        return participacionDAO.listarPorCliente(id_cliente);
    }

    public List<Cliente> listarClientesDeExpedicion(String id_expedicion) {
        ClienteService clienteService = ClienteService.getInstance();
        return listarPorExpedicion(id_expedicion).stream()
                .map(p -> clienteService.obtenerPorId(p.getId_cliente()))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
    }

    public List<Participacion> listarCimasCompletadasPorCliente(String id_cliente) {
        if (id_cliente == null || id_cliente.isBlank()) {
            return List.of();
        }
        return listarPorCliente(id_cliente).stream()
                .filter(Participacion::isCima_completada)
                .collect(Collectors.toList());
    }

    public boolean registrarCima(String id_expedicion, String id_cliente, boolean cima_completada) {
        Optional<Participacion> participacionOpt = obtener(id_expedicion, id_cliente);
        if (participacionOpt.isEmpty()) {
            return false;
        }
        Participacion participacion = participacionOpt.get();
        participacion.setCima_completada(cima_completada);
        return participacionDAO.actualizar(participacion);
    }

    public boolean registrarAsistencia(String id_expedicion, String id_cliente, boolean asistencia) {
        Optional<Participacion> participacionOpt = obtener(id_expedicion, id_cliente);
        if (participacionOpt.isEmpty()) {
            return false;
        }
        Participacion participacion = participacionOpt.get();
        participacion.setAsistencia(asistencia);
        return participacionDAO.actualizar(participacion);
    }

    public List<Participacion> listar() {
        return participacionDAO.listar();
    }

    public boolean actualizar(Participacion participacion) {
        if (participacion == null
                || participacion.getId_expedicion() == null || participacion.getId_expedicion().isBlank()
                || participacion.getId_cliente() == null || participacion.getId_cliente().isBlank()) {
            return false;
        }
        if (participacionDAO.buscar(participacion.getId_expedicion(), participacion.getId_cliente()).isEmpty()) {
            return false;
        }
        if (ExpedicionService.getInstance().obtenerPorId(participacion.getId_expedicion()).isEmpty()) {
            return false;
        }
        if (ClienteService.getInstance().obtenerPorId(participacion.getId_cliente()).isEmpty()) {
            return false;
        }
        return participacionDAO.actualizar(participacion);
    }

    public boolean eliminar(String id_expedicion, String id_cliente) {
        if (id_expedicion == null || id_expedicion.isBlank() || id_cliente == null || id_cliente.isBlank()) {
            return false;
        }
        return participacionDAO.eliminar(id_expedicion, id_cliente);
    }
}
