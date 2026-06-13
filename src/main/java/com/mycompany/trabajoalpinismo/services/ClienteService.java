/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.services;

import com.mycompany.trabajoalpinismo.DAOs.ClienteDAO;
import com.mycompany.trabajoalpinismo.models.Cliente;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class ClienteService {

    private static ClienteService instancia;
    private final ClienteDAO clienteDAO;

    private ClienteService() {
        clienteDAO = ClienteDAO.getInstance();
    }

    public static ClienteService getInstance() {
        if (instancia == null) {
            instancia = new ClienteService();
        }
        return instancia;
    }

    public boolean crear(Cliente cliente) {
        if (cliente == null || cliente.getId_cliente() == null || cliente.getId_cliente().isBlank()) {
            return false;
        }
        if (clienteDAO.buscarPorId(cliente.getId_cliente()).isPresent()) {
            return false;
        }
        clienteDAO.insertar(cliente);
        return true;
    }

    public Optional<Cliente> obtenerPorId(String id_cliente) {
        if (id_cliente == null || id_cliente.isBlank()) {
            return Optional.empty();
        }
        return clienteDAO.buscarPorId(id_cliente);
    }

    public List<Cliente> listar() {
        return clienteDAO.listar();
    }

    public boolean actualizar(Cliente cliente) {
        if (cliente == null || cliente.getId_cliente() == null || cliente.getId_cliente().isBlank()) {
            return false;
        }
        if (clienteDAO.buscarPorId(cliente.getId_cliente()).isEmpty()) {
            return false;
        }
        return clienteDAO.actualizar(cliente);
    }

    public boolean eliminar(String id_cliente) {
        if (id_cliente == null || id_cliente.isBlank()) {
            return false;
        }
        return clienteDAO.eliminarPorId(id_cliente);
    }
}
