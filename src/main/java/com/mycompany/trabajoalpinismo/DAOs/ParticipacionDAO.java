/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.DAOs;

import com.mycompany.trabajoalpinismo.models.Participacion;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 *
 * @author josei
 */
public class ParticipacionDAO {

    private static ParticipacionDAO instancia;
    private final ArrayList<Participacion> participaciones;

    private ParticipacionDAO() {
        participaciones = new ArrayList<>();
    }

    public static ParticipacionDAO getInstance() {
        if (instancia == null) {
            instancia = new ParticipacionDAO();
        }
        return instancia;
    }

    public void insertar(Participacion participacion) {
        participaciones.add(participacion);
    }

    public Optional<Participacion> buscar(String id_expedicion, String id_cliente) {
        return participaciones.stream()
                .filter(p -> p.getId_expedicion().equals(id_expedicion) && p.getId_cliente().equals(id_cliente))
                .findFirst();
    }

    public List<Participacion> listarPorExpedicion(String id_expedicion) {
        return participaciones.stream()
                .filter(p -> p.getId_expedicion().equals(id_expedicion))
                .collect(Collectors.toList());
    }

    public List<Participacion> listarPorCliente(String id_cliente) {
        return participaciones.stream()
                .filter(p -> p.getId_cliente().equals(id_cliente))
                .collect(Collectors.toList());
    }

    public List<Participacion> listar() {
        return new ArrayList<>(participaciones);
    }

    public boolean actualizar(Participacion participacion) {
        for (int i = 0; i < participaciones.size(); i++) {
            Participacion actual = participaciones.get(i);
            if (actual.getId_expedicion().equals(participacion.getId_expedicion())
                    && actual.getId_cliente().equals(participacion.getId_cliente())) {
                participaciones.set(i, participacion);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String id_expedicion, String id_cliente) {
        return participaciones.removeIf(p -> p.getId_expedicion().equals(id_expedicion) && p.getId_cliente().equals(id_cliente));
    }
}
