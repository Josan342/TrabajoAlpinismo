/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.console;

import com.mycompany.trabajoalpinismo.models.Cliente;
import com.mycompany.trabajoalpinismo.models.Curso;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.models.Expedicion;
import com.mycompany.trabajoalpinismo.models.Guia;
import com.mycompany.trabajoalpinismo.models.Medico;
import com.mycompany.trabajoalpinismo.models.Montaña;
import com.mycompany.trabajoalpinismo.models.Participacion;
import com.mycompany.trabajoalpinismo.models.Ruta;
import com.mycompany.trabajoalpinismo.services.ClienteService;
import com.mycompany.trabajoalpinismo.services.CursoService;
import com.mycompany.trabajoalpinismo.services.ExpedicionService;
import com.mycompany.trabajoalpinismo.services.MontañaService;
import com.mycompany.trabajoalpinismo.services.ParticipacionService;
import com.mycompany.trabajoalpinismo.services.RutaService;
import com.mycompany.trabajoalpinismo.services.TrabajadorService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class ControladorConsola {

    private final VistaConsola vista;
    private final CursoService cursoService;
    private final RutaService rutaService;
    private final MontañaService montanaService;
    private final TrabajadorService trabajadorService;
    private final ParticipacionService participacionService;
    private final ExpedicionService expedicionService;
    private final ClienteService clienteService;
    private final SimpleDateFormat formatoFecha;

    public ControladorConsola() {
        vista = new VistaConsola();
        cursoService = CursoService.getInstance();
        rutaService = RutaService.getInstance();
        montanaService = MontañaService.getInstance();
        trabajadorService = TrabajadorService.getInstance();
        participacionService = ParticipacionService.getInstance();
        expedicionService = ExpedicionService.getInstance();
        clienteService = ClienteService.getInstance();
        formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            vista.mostrarMenuPrincipal();
            int opcion = vista.leerEntero();
            switch (opcion) {
                case 1 -> menuFormacion();
                case 2 -> menuCatalogoExcursiones();
                case 3 -> menuEmpleados();
                case 4 -> menuParticipaciones();
                case 5 -> menuRegistroCima();
                case 6 -> menuExpediciones();
                case 0 -> salir = true;
                default -> vista.mostrarError("Opcion no valida.");
            }
        }
        vista.mostrarMensaje("Hasta pronto.");
    }

    private void menuFormacion() {
        vista.mostrarTitulo("Programas de formacion por dificultad");
        Map<Nivel, List<Curso>> cursos = cursoService.listarAgrupadosPorDificultad();
        if (cursos.isEmpty()) {
            vista.mostrarMensaje("No hay cursos registrados.");
        } else {
            cursos.forEach((nivel, lista) -> {
                vista.mostrarMensaje("\n--- Dificultad: " + nivel + " ---");
                lista.forEach(c -> vista.mostrarMensaje("  " + c));
            });
        }
        vista.pausar();
    }

    private void menuCatalogoExcursiones() {
        vista.mostrarTitulo("Catalogo de excursiones por montana y dificultad");
        List<Montaña> montanas = montanaService.listar();
        if (montanas.isEmpty()) {
            vista.mostrarMensaje("No hay montanas registradas.");
        } else {
            for (Montaña montana : montanas) {
                vista.mostrarMensaje("\n=== Montaña: " + montana.getName() + " (" + montana.getId_montana() + ") ===");
                for (Nivel nivel : Nivel.values()) {
                    List<Ruta> rutas = rutaService.listarPorMontanaYDificultad(montana.getId_montana(), nivel);
                    if (!rutas.isEmpty()) {
                        vista.mostrarMensaje("  Dificultad " + nivel + ":");
                        rutas.forEach(r -> vista.mostrarMensaje("    " + r));
                    }
                }
            }
        }
        vista.pausar();
    }

    private void menuEmpleados() {
        boolean volver = false;
        while (!volver) {
            vista.mostrarTitulo("Gestion de empleados en expediciones");
            System.out.println("1. Listar guias");
            System.out.println("2. Listar medicos");
            System.out.println("3. Asignar guia y medico a expedicion");
            System.out.println("4. Ver empleados asignados a una expedicion");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");
            int opcion = vista.leerEntero();
            switch (opcion) {
                case 1 -> listarGuias();
                case 2 -> listarMedicos();
                case 3 -> asignarEmpleados();
                case 4 -> verEmpleadosExpedicion();
                case 0 -> volver = true;
                default -> vista.mostrarError("Opcion no valida.");
            }
        }
    }

    private void listarGuias() {
        List<Guia> guias = trabajadorService.listarGuias();
        if (guias.isEmpty()) {
            vista.mostrarMensaje("No hay guias registrados.");
        } else {
            guias.forEach(g -> vista.mostrarMensaje(g.getId_guia() + " - " + g.getName() + " " + g.getLastname()
                    + " | Titulacion: " + g.getTitulacion()));
        }
        vista.pausar();
    }

    private void listarMedicos() {
        List<Medico> medicos = trabajadorService.listarMedicos();
        if (medicos.isEmpty()) {
            vista.mostrarMensaje("No hay medicos registrados.");
        } else {
            medicos.forEach(m -> vista.mostrarMensaje(m.getId_medico() + " - Dr. " + m.getName() + " " + m.getLastname()
                    + " | Especialidad: " + m.getMedical_speciality()));
        }
        vista.pausar();
    }

    private void asignarEmpleados() {
        String idExpedicion = vista.leerLinea("ID expedicion: ");
        String idGuia = vista.leerLinea("ID guia: ");
        String idMedico = vista.leerLinea("ID medico: ");
        if (expedicionService.asignarEmpleados(idExpedicion, idGuia, idMedico)) {
            vista.mostrarExito("Empleados asignados correctamente.");
        } else {
            vista.mostrarError("No se pudo asignar. Verifique los IDs.");
        }
        vista.pausar();
    }

    private void verEmpleadosExpedicion() {
        String idExpedicion = vista.leerLinea("ID expedicion: ");
        Optional<Expedicion> expedicion = expedicionService.obtenerPorId(idExpedicion);
        if (expedicion.isEmpty()) {
            vista.mostrarError("Expedicion no encontrada.");
        } else {
            Expedicion e = expedicion.get();
            trabajadorService.buscarGuiaPorId(e.getId_guia())
                    .ifPresentOrElse(
                            g -> vista.mostrarMensaje("Guia: " + g.getName() + " " + g.getLastname() + " (" + g.getId_guia() + ")"),
                            () -> vista.mostrarMensaje("Guia: no asignado"));
            trabajadorService.buscarMedicoPorId(e.getId_medico())
                    .ifPresentOrElse(
                            m -> vista.mostrarMensaje("Medico: " + m.getName() + " " + m.getLastname() + " (" + m.getId_medico() + ")"),
                            () -> vista.mostrarMensaje("Medico: no asignado"));
        }
        vista.pausar();
    }

    private void menuParticipaciones() {
        boolean volver = false;
        while (!volver) {
            vista.mostrarTitulo("Gestion de participaciones de clientes");
            System.out.println("1. Listar todas las participaciones");
            System.out.println("2. Inscribir cliente en expedicion");
            System.out.println("3. Listar participantes de una expedicion");
            System.out.println("4. Eliminar participacion");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");
            int opcion = vista.leerEntero();
            switch (opcion) {
                case 1 -> listarParticipaciones();
                case 2 -> inscribirParticipacion();
                case 3 -> listarParticipantesExpedicion();
                case 4 -> eliminarParticipacion();
                case 0 -> volver = true;
                default -> vista.mostrarError("Opcion no valida.");
            }
        }
    }

    private void listarParticipaciones() {
        List<Participacion> participaciones = participacionService.listar();
        if (participaciones.isEmpty()) {
            vista.mostrarMensaje("No hay participaciones registradas.");
        } else {
            participaciones.forEach(p -> vista.mostrarMensaje(p.toString()));
        }
        vista.pausar();
    }

    private void inscribirParticipacion() {
        String idExpedicion = vista.leerLinea("ID expedicion: ");
        String idCliente = vista.leerLinea("ID cliente: ");
        Participacion participacion = new Participacion(idExpedicion, idCliente);
        if (participacionService.crear(participacion)) {
            vista.mostrarExito("Cliente inscrito correctamente.");
        } else {
            vista.mostrarError("No se pudo inscribir. Verifique los IDs o si ya existe.");
        }
        vista.pausar();
    }

    private void listarParticipantesExpedicion() {
        String idExpedicion = vista.leerLinea("ID expedicion: ");
        List<Cliente> clientes = participacionService.listarClientesDeExpedicion(idExpedicion);
        if (clientes.isEmpty()) {
            vista.mostrarMensaje("No hay participantes en esta expedicion.");
        } else {
            clientes.forEach(c -> vista.mostrarMensaje(c.getId_cliente() + " - " + c.getName() + " " + c.getLastname()));
        }
        vista.pausar();
    }

    private void eliminarParticipacion() {
        String idExpedicion = vista.leerLinea("ID expedicion: ");
        String idCliente = vista.leerLinea("ID cliente: ");
        if (participacionService.eliminar(idExpedicion, idCliente)) {
            vista.mostrarExito("Participacion eliminada.");
        } else {
            vista.mostrarError("No se pudo eliminar la participacion.");
        }
        vista.pausar();
    }

    private void menuRegistroCima() {
        boolean volver = false;
        while (!volver) {
            vista.mostrarTitulo("Registro de cima y asistencia");
            System.out.println("1. Registrar cima completada");
            System.out.println("2. Registrar asistencia");
            System.out.println("3. Ver historial de cimas de un cliente");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");
            int opcion = vista.leerEntero();
            switch (opcion) {
                case 1 -> registrarCima();
                case 2 -> registrarAsistencia();
                case 3 -> historialCimasCliente();
                case 0 -> volver = true;
                default -> vista.mostrarError("Opcion no valida.");
            }
        }
    }

    private void registrarCima() {
        String idExpedicion = vista.leerLinea("ID expedicion: ");
        String idCliente = vista.leerLinea("ID cliente: ");
        boolean cima = vista.leerBoolean("Cima completada");
        if (participacionService.registrarCima(idExpedicion, idCliente, cima)) {
            vista.mostrarExito("Registro de cima actualizado.");
        } else {
            vista.mostrarError("No se pudo registrar. Verifique la participacion.");
        }
        vista.pausar();
    }

    private void registrarAsistencia() {
        String idExpedicion = vista.leerLinea("ID expedicion: ");
        String idCliente = vista.leerLinea("ID cliente: ");
        boolean asistencia = vista.leerBoolean("Asistio a la expedicion");
        if (participacionService.registrarAsistencia(idExpedicion, idCliente, asistencia)) {
            vista.mostrarExito("Asistencia actualizada.");
        } else {
            vista.mostrarError("No se pudo registrar. Verifique la participacion.");
        }
        vista.pausar();
    }

    private void historialCimasCliente() {
        String idCliente = vista.leerLinea("ID cliente: ");
        List<Participacion> cimas = participacionService.listarCimasCompletadasPorCliente(idCliente);
        if (cimas.isEmpty()) {
            vista.mostrarMensaje("Este cliente no tiene cimas completadas registradas.");
        } else {
            vista.mostrarMensaje("Cimas completadas:");
            cimas.forEach(p -> vista.mostrarMensaje("  Expedicion " + p.getId_expedicion()
                    + " | Inscripcion: " + p.getFecha_inscripcion()));
        }
        vista.pausar();
    }

    private void menuExpediciones() {
        boolean volver = false;
        while (!volver) {
            vista.mostrarTitulo("Mantenimiento del catalogo de expediciones");
            System.out.println("1. Listar expediciones por montana");
            System.out.println("2. Crear expedicion");
            System.out.println("3. Actualizar expedicion");
            System.out.println("4. Eliminar expedicion");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");
            int opcion = vista.leerEntero();
            switch (opcion) {
                case 1 -> listarExpedicionesPorMontana();
                case 2 -> crearExpedicion();
                case 3 -> actualizarExpedicion();
                case 4 -> eliminarExpedicion();
                case 0 -> volver = true;
                default -> vista.mostrarError("Opcion no valida.");
            }
        }
    }

    private void listarExpedicionesPorMontana() {
        Map<String, List<Expedicion>> agrupadas = expedicionService.listarAgrupadasPorMontana();
        if (agrupadas.isEmpty()) {
            vista.mostrarMensaje("No hay expediciones registradas.");
        } else {
            agrupadas.forEach((idMontana, expediciones) -> {
                String nombreMontana = montanaService.obtenerPorId(idMontana)
                        .map(Montaña::getName)
                        .orElse(idMontana);
                vista.mostrarMensaje("\n=== Montaña: " + nombreMontana + " ===");
                expediciones.forEach(e -> vista.mostrarMensaje("  " + e));
            });
        }
        vista.pausar();
    }

    private void crearExpedicion() {
        try {
            String id = vista.leerLinea("ID expedicion: ");
            Date inicio = formatoFecha.parse(vista.leerLinea("Fecha inicio (yyyy-MM-dd): "));
            Date fin = formatoFecha.parse(vista.leerLinea("Fecha fin (yyyy-MM-dd): "));
            String idRuta = vista.leerLinea("ID ruta: ");
            String idGuia = vista.leerLinea("ID guia: ");
            String idMedico = vista.leerLinea("ID medico: ");
            Expedicion expedicion = new Expedicion(id, inicio, fin, idRuta, idGuia, idMedico);
            if (expedicionService.crear(expedicion)) {
                vista.mostrarExito("Expedicion creada correctamente.");
            } else {
                vista.mostrarError("No se pudo crear. Verifique los datos.");
            }
        } catch (ParseException e) {
            vista.mostrarError("Formato de fecha invalido. Use yyyy-MM-dd.");
        }
        vista.pausar();
    }

    private void actualizarExpedicion() {
        String id = vista.leerLinea("ID expedicion a actualizar: ");
        Optional<Expedicion> opt = expedicionService.obtenerPorId(id);
        if (opt.isEmpty()) {
            vista.mostrarError("Expedicion no encontrada.");
            vista.pausar();
            return;
        }
        try {
            Expedicion expedicion = opt.get();
            Date inicio = formatoFecha.parse(vista.leerLinea("Nueva fecha inicio (yyyy-MM-dd) [" + formatoFecha.format(expedicion.getFecha_inicio()) + "]: "));
            Date fin = formatoFecha.parse(vista.leerLinea("Nueva fecha fin (yyyy-MM-dd) [" + formatoFecha.format(expedicion.getFecha_fin()) + "]: "));
            String idRuta = vista.leerLinea("ID ruta [" + expedicion.getId_ruta() + "]: ");
            String idGuia = vista.leerLinea("ID guia [" + expedicion.getId_guia() + "]: ");
            String idMedico = vista.leerLinea("ID medico [" + expedicion.getId_medico() + "]: ");
            if (idRuta.isBlank()) {
                idRuta = expedicion.getId_ruta();
            }
            if (idGuia.isBlank()) {
                idGuia = expedicion.getId_guia();
            }
            if (idMedico.isBlank()) {
                idMedico = expedicion.getId_medico();
            }
            Expedicion actualizada = new Expedicion(id, inicio, fin, idRuta, idGuia, idMedico);
            if (expedicionService.actualizar(actualizada)) {
                vista.mostrarExito("Expedicion actualizada.");
            } else {
                vista.mostrarError("No se pudo actualizar.");
            }
        } catch (ParseException e) {
            vista.mostrarError("Formato de fecha invalido. Use yyyy-MM-dd.");
        }
        vista.pausar();
    }

    private void eliminarExpedicion() {
        String id = vista.leerLinea("ID expedicion a eliminar: ");
        if (expedicionService.eliminar(id)) {
            vista.mostrarExito("Expedicion eliminada.");
        } else {
            vista.mostrarError("No se pudo eliminar la expedicion.");
        }
        vista.pausar();
    }
}
