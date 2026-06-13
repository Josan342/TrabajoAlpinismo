/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.DAOs;

import com.mycompany.trabajoalpinismo.models.Cliente;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class ClienteDAO {

    private static ClienteDAO instancia;
    private final ArrayList<Cliente> clientes;

    private ClienteDAO() {
        clientes = new ArrayList<>();
    }

    public static ClienteDAO getInstance() {
        if (instancia == null) {
            instancia = new ClienteDAO();
        }
        return instancia;
    }

    public void insertar(Cliente cliente) {
        clientes.add(cliente);
    }

    public Optional<Cliente> buscarPorId(String id_cliente) {
        return clientes.stream()
                .filter(c -> c.getId_cliente().equals(id_cliente))
                .findFirst();
    }

    public List<Cliente> listar() {
        return new ArrayList<>(clientes);
    }

    public boolean actualizar(Cliente cliente) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId_cliente().equals(cliente.getId_cliente())) {
                clientes.set(i, cliente);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPorId(String id_cliente) {
        return clientes.removeIf(c -> c.getId_cliente().equals(id_cliente));
    }
}
