package com.mycompany.trabajoalpinismo.services;

import com.mycompany.trabajoalpinismo.models.Cliente;
import com.mycompany.trabajoalpinismo.models.Expedicion;
import com.mycompany.trabajoalpinismo.models.Guia;
import com.mycompany.trabajoalpinismo.models.Medico;
import com.mycompany.trabajoalpinismo.models.Persona;
import com.mycompany.trabajoalpinismo.models.Trabajador;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PersonaService {

    private static PersonaService instancia;
    private final ClienteService clienteService;
    private final TrabajadorService trabajadorService;
    private final ParticipacionService participacionService;
    private final ExpedicionService expedicionService;

    private PersonaService() {
        clienteService = ClienteService.getInstance();
        trabajadorService = TrabajadorService.getInstance();
        participacionService = ParticipacionService.getInstance();
        expedicionService = ExpedicionService.getInstance();
    }

    public static PersonaService getInstance() {
        if (instancia == null) {
            instancia = new PersonaService();
        }
        return instancia;
    }

    public List<Persona> listarTodas() {
        List<Persona> personas = new ArrayList<>();
        personas.addAll(clienteService.listar());
        personas.addAll(trabajadorService.listar());
        return personas;
    }

    public String describir(Persona persona) {
        if (persona == null) {
            return "";
        }
        return persona.getResumen();
    }

    public Optional<Persona> obtenerPorIdentificador(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }
        Optional<Cliente> cliente = clienteService.obtenerPorId(id);
        if (cliente.isPresent()) {
            return Optional.of(cliente.get());
        }
        Optional<Guia> guia = trabajadorService.buscarGuiaPorId(id);
        if (guia.isPresent()) {
            return Optional.of(guia.get());
        }
        Optional<Medico> medico = trabajadorService.buscarMedicoPorId(id);
        if (medico.isPresent()) {
            return Optional.of(medico.get());
        }
        return trabajadorService.obtenerPorId(id).map(t -> (Persona) t);
    }

    public boolean crear(Persona persona) {
        if (persona instanceof Cliente cliente) {
            return clienteService.crear(cliente);
        }
        if (persona instanceof Trabajador trabajador) {
            return trabajadorService.crear(trabajador);
        }
        return false;
    }

    public boolean actualizar(Persona persona) {
        if (persona instanceof Cliente cliente) {
            return clienteService.actualizar(cliente);
        }
        if (persona instanceof Trabajador trabajador) {
            return trabajadorService.actualizar(trabajador);
        }
        return false;
    }

    public boolean eliminarCliente(String id_cliente) {
        if (id_cliente == null || id_cliente.isBlank()) {
            return false;
        }
        if (!participacionService.listarPorCliente(id_cliente).isEmpty()) {
            return false;
        }
        return clienteService.eliminar(id_cliente);
    }

    public boolean eliminarTrabajador(String id_trabajador) {
        if (id_trabajador == null || id_trabajador.isBlank()) {
            return false;
        }
        Optional<Trabajador> trabajadorOpt = trabajadorService.obtenerPorId(id_trabajador);
        if (trabajadorOpt.isEmpty()) {
            return false;
        }
        Trabajador trabajador = trabajadorOpt.get();
        if (trabajador instanceof Guia guia && estaGuiaEnExpedicion(guia.getId_guia())) {
            return false;
        }
        if (trabajador instanceof Medico medico && estaMedicoEnExpedicion(medico.getId_medico())) {
            return false;
        }
        return trabajadorService.eliminar(id_trabajador);
    }

    public String mensajeErrorEliminacionCliente(String id_cliente) {
        if (!participacionService.listarPorCliente(id_cliente).isEmpty()) {
            return "No se puede eliminar: el cliente tiene participaciones registradas.";
        }
        return "No se pudo eliminar el cliente.";
    }

    public String mensajeErrorEliminacionTrabajador(String id_trabajador) {
        Optional<Trabajador> trabajadorOpt = trabajadorService.obtenerPorId(id_trabajador);
        if (trabajadorOpt.isEmpty()) {
            return "Empleado no encontrado.";
        }
        Trabajador trabajador = trabajadorOpt.get();
        if (trabajador instanceof Guia guia && estaGuiaEnExpedicion(guia.getId_guia())) {
            return "No se puede eliminar: el guia esta asignado a una expedicion.";
        }
        if (trabajador instanceof Medico medico && estaMedicoEnExpedicion(medico.getId_medico())) {
            return "No se puede eliminar: el medico esta asignado a una expedicion.";
        }
        return "No se pudo eliminar el empleado.";
    }

    private boolean estaGuiaEnExpedicion(String id_guia) {
        for (Expedicion expedicion : expedicionService.listar()) {
            if (id_guia.equals(expedicion.getId_guia())) {
                return true;
            }
        }
        return false;
    }

    private boolean estaMedicoEnExpedicion(String id_medico) {
        for (Expedicion expedicion : expedicionService.listar()) {
            if (id_medico.equals(expedicion.getId_medico())) {
                return true;
            }
        }
        return false;
    }
}
