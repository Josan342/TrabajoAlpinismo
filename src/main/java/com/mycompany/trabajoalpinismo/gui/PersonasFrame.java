package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Cliente;
import com.mycompany.trabajoalpinismo.models.Expedicion;
import com.mycompany.trabajoalpinismo.models.Guia;
import com.mycompany.trabajoalpinismo.models.Medico;
import com.mycompany.trabajoalpinismo.models.Persona;
import com.mycompany.trabajoalpinismo.models.Trabajador;
import com.mycompany.trabajoalpinismo.services.ClienteService;
import com.mycompany.trabajoalpinismo.services.ExpedicionService;
import com.mycompany.trabajoalpinismo.services.PersonaService;
import com.mycompany.trabajoalpinismo.services.TrabajadorService;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import java.util.Optional;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class PersonasFrame extends JFrame {

    private final PersonaService personaService = PersonaService.getInstance();
    private final ClienteService clienteService = ClienteService.getInstance();
    private final TrabajadorService trabajadorService = TrabajadorService.getInstance();
    private final ExpedicionService expedicionService = ExpedicionService.getInstance();

    private DefaultTableModel modelTodas;
    private DefaultTableModel modelClientes;
    private DefaultTableModel modelGuias;
    private DefaultTableModel modelMedicos;

    private JTable tablaTodas;
    private JTable tablaClientes;
    private JTable tablaGuias;
    private JTable tablaMedicos;

    public PersonasFrame(JFrame parent) {
        setTitle("Gestion de personas (clientes y empleados)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(860, 560));
        setLocationRelativeTo(parent);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Todas las personas", crearTabTodas());
        tabs.addTab("Clientes", crearTabClientes());
        tabs.addTab("Guias", crearTabGuias());
        tabs.addTab("Medicos", crearTabMedicos());
        tabs.addTab("Asignar a expedicion", crearTabAsignar());
        tabs.addTab("Consultar expedicion", crearTabConsultarExpedicion());

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(tabs, BorderLayout.CENTER);
        panel.add(VentanaUtil.crearPanelInferior(this), BorderLayout.SOUTH);

        getContentPane().add(panel);
        pack();
    }

    private JPanel crearTabTodas() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        modelTodas = new DefaultTableModel(
                new String[]{"Tipo", "ID", "Nombre", "Apellido", "Resumen"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaTodas = new JTable(modelTodas);
        tablaTodas.setAutoCreateRowSorter(true);
        recargarTodas();

        JButton verDetalle = new JButton("Ver detalle");
        verDetalle.addActionListener(e -> {
            Persona persona = obtenerPersonaSeleccionada(tablaTodas, modelTodas);
            if (persona == null) {
                GuiUtil.mostrarError(this, "Seleccione una persona de la tabla.");
                return;
            }
            GuiUtil.mostrarExito(this, personaService.describir(persona));
        });

        JPanel inferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        inferior.add(verDetalle);

        panel.add(new JScrollPane(tablaTodas), BorderLayout.CENTER);
        panel.add(inferior, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearTabClientes() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        modelClientes = crearModelCrud(new String[]{"ID", "Nombre", "Apellido", "Nivel", "Telefono"});
        tablaClientes = new JTable(modelClientes);
        tablaClientes.setAutoCreateRowSorter(true);
        recargarClientes();

        JPanel botones = crearBotonesCrud(
                () -> new ClienteDialog(this, null, this::recargarTodo).setVisible(true),
                this::editarCliente,
                this::eliminarCliente);

        panel.add(new JScrollPane(tablaClientes), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearTabGuias() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        modelGuias = crearModelCrud(new String[]{"ID Guia", "Nombre", "Apellido", "Titulacion", "Formador"});
        tablaGuias = new JTable(modelGuias);
        tablaGuias.setAutoCreateRowSorter(true);
        recargarGuias();

        JPanel botones = crearBotonesCrud(
                () -> new EmpleadoDialog(this, null, this::recargarTodo, EmpleadoDialog.TipoEmpleado.GUIA).setVisible(true),
                this::editarGuia,
                this::eliminarGuia);

        panel.add(new JScrollPane(tablaGuias), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearTabMedicos() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        modelMedicos = crearModelCrud(new String[]{"ID Medico", "Nombre", "Apellido", "Especialidad", "Colegiado"});
        tablaMedicos = new JTable(modelMedicos);
        tablaMedicos.setAutoCreateRowSorter(true);
        recargarMedicos();

        JPanel botones = crearBotonesCrud(
                () -> new EmpleadoDialog(this, null, this::recargarTodo, EmpleadoDialog.TipoEmpleado.MEDICO).setVisible(true),
                this::editarMedico,
                this::eliminarMedico);

        panel.add(new JScrollPane(tablaMedicos), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearTabAsignar() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JComboBox<ExpedicionItem> comboExpedicion = new JComboBox<>();
        JComboBox<GuiaItem> comboGuia = new JComboBox<>();
        JComboBox<MedicoItem> comboMedico = new JComboBox<>();
        cargarCombosAsignar(comboExpedicion, comboGuia, comboMedico);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Expedicion:"), gbc);
        gbc.gridx = 1;
        panel.add(comboExpedicion, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Guia:"), gbc);
        gbc.gridx = 1;
        panel.add(comboGuia, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Medico:"), gbc);
        gbc.gridx = 1;
        panel.add(comboMedico, gbc);

        JButton asignar = new JButton("Asignar");
        asignar.addActionListener(e -> {
            ExpedicionItem expItem = (ExpedicionItem) comboExpedicion.getSelectedItem();
            GuiaItem guiaItem = (GuiaItem) comboGuia.getSelectedItem();
            MedicoItem medicoItem = (MedicoItem) comboMedico.getSelectedItem();
            if (expItem == null || guiaItem == null || medicoItem == null) {
                GuiUtil.mostrarError(this, "Seleccione expedicion, guia y medico.");
                return;
            }
            if (expedicionService.asignarEmpleados(expItem.id, guiaItem.id, medicoItem.id)) {
                GuiUtil.mostrarExito(this, "Empleados asignados correctamente.");
            } else {
                GuiUtil.mostrarError(this, "No se pudo asignar. Verifique los datos.");
            }
        });

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(asignar, gbc);
        return panel;
    }

    private JPanel crearTabConsultarExpedicion() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<ExpedicionItem> comboExpedicion = new JComboBox<>();
        for (Expedicion exp : expedicionService.listar()) {
            comboExpedicion.addItem(new ExpedicionItem(exp.getId_expedicion()));
        }
        JButton consultar = new JButton("Consultar");
        JTextArea resultado = new JTextArea(8, 40);
        resultado.setEditable(false);
        resultado.setBorder(new TitledBorder("Empleados asignados"));

        consultar.addActionListener(e -> {
            ExpedicionItem item = (ExpedicionItem) comboExpedicion.getSelectedItem();
            if (item == null) {
                resultado.setText("");
                return;
            }
            Optional<Expedicion> expedicion = expedicionService.obtenerPorId(item.id);
            if (expedicion.isEmpty()) {
                resultado.setText("Expedicion no encontrada.");
                return;
            }
            Expedicion exp = expedicion.get();
            StringBuilder sb = new StringBuilder();
            trabajadorService.buscarGuiaPorId(exp.getId_guia())
                    .ifPresentOrElse(
                            g -> sb.append("Guia: ").append(personaService.describir(g)).append("\n"),
                            () -> sb.append("Guia: no asignado\n"));
            trabajadorService.buscarMedicoPorId(exp.getId_medico())
                    .ifPresentOrElse(
                            m -> sb.append("Medico: ").append(personaService.describir(m)),
                            () -> sb.append("Medico: no asignado"));
            resultado.setText(sb.toString());
        });

        superior.add(new JLabel("Expedicion:"));
        superior.add(comboExpedicion);
        superior.add(consultar);

        panel.add(superior, BorderLayout.NORTH);
        panel.add(new JScrollPane(resultado), BorderLayout.CENTER);
        return panel;
    }

    private DefaultTableModel crearModelCrud(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JPanel crearBotonesCrud(Runnable nuevo, Runnable editar, Runnable eliminar) {
        JButton btnNuevo = new JButton("Nuevo");
        btnNuevo.addActionListener(e -> nuevo.run());
        JButton btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> editar.run());
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminar.run());

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.add(btnNuevo);
        panel.add(btnEditar);
        panel.add(btnEliminar);
        return panel;
    }

    private void editarCliente() {
        String id = obtenerIdSeleccionado(tablaClientes, modelClientes);
        if (id == null) {
            GuiUtil.mostrarError(this, "Seleccione un cliente.");
            return;
        }
        clienteService.obtenerPorId(id).ifPresentOrElse(
                c -> new ClienteDialog(this, c, this::recargarTodo).setVisible(true),
                () -> GuiUtil.mostrarError(this, "Cliente no encontrado."));
    }

    private void eliminarCliente() {
        String id = obtenerIdSeleccionado(tablaClientes, modelClientes);
        if (id == null) {
            GuiUtil.mostrarError(this, "Seleccione un cliente.");
            return;
        }
        if (!GuiUtil.confirmar(this, "Eliminar cliente " + id + "?")) {
            return;
        }
        if (personaService.eliminarCliente(id)) {
            GuiUtil.mostrarExito(this, "Cliente eliminado.");
            recargarTodo();
        } else {
            GuiUtil.mostrarError(this, personaService.mensajeErrorEliminacionCliente(id));
        }
    }

    private void editarGuia() {
        String idGuia = obtenerIdSeleccionado(tablaGuias, modelGuias);
        if (idGuia == null) {
            GuiUtil.mostrarError(this, "Seleccione un guia.");
            return;
        }
        trabajadorService.buscarGuiaPorId(idGuia).ifPresentOrElse(
                g -> new EmpleadoDialog(this, g, this::recargarTodo).setVisible(true),
                () -> GuiUtil.mostrarError(this, "Guia no encontrado."));
    }

    private void eliminarGuia() {
        String idGuia = obtenerIdSeleccionado(tablaGuias, modelGuias);
        if (idGuia == null) {
            GuiUtil.mostrarError(this, "Seleccione un guia.");
            return;
        }
        Optional<Guia> guiaOpt = trabajadorService.buscarGuiaPorId(idGuia);
        if (guiaOpt.isEmpty()) {
            GuiUtil.mostrarError(this, "Guia no encontrado.");
            return;
        }
        String idTrabajador = guiaOpt.get().getId_trabajador();
        if (!GuiUtil.confirmar(this, "Eliminar guia " + idGuia + "?")) {
            return;
        }
        if (personaService.eliminarTrabajador(idTrabajador)) {
            GuiUtil.mostrarExito(this, "Guia eliminado.");
            recargarTodo();
        } else {
            GuiUtil.mostrarError(this, personaService.mensajeErrorEliminacionTrabajador(idTrabajador));
        }
    }

    private void editarMedico() {
        String idMedico = obtenerIdSeleccionado(tablaMedicos, modelMedicos);
        if (idMedico == null) {
            GuiUtil.mostrarError(this, "Seleccione un medico.");
            return;
        }
        trabajadorService.buscarMedicoPorId(idMedico).ifPresentOrElse(
                m -> new EmpleadoDialog(this, m, this::recargarTodo).setVisible(true),
                () -> GuiUtil.mostrarError(this, "Medico no encontrado."));
    }

    private void eliminarMedico() {
        String idMedico = obtenerIdSeleccionado(tablaMedicos, modelMedicos);
        if (idMedico == null) {
            GuiUtil.mostrarError(this, "Seleccione un medico.");
            return;
        }
        Optional<Medico> medicoOpt = trabajadorService.buscarMedicoPorId(idMedico);
        if (medicoOpt.isEmpty()) {
            GuiUtil.mostrarError(this, "Medico no encontrado.");
            return;
        }
        String idTrabajador = medicoOpt.get().getId_trabajador();
        if (!GuiUtil.confirmar(this, "Eliminar medico " + idMedico + "?")) {
            return;
        }
        if (personaService.eliminarTrabajador(idTrabajador)) {
            GuiUtil.mostrarExito(this, "Medico eliminado.");
            recargarTodo();
        } else {
            GuiUtil.mostrarError(this, personaService.mensajeErrorEliminacionTrabajador(idTrabajador));
        }
    }

    private Persona obtenerPersonaSeleccionada(JTable tabla, DefaultTableModel model) {
        String id = obtenerIdSeleccionado(tabla, model, 1);
        if (id == null) {
            return null;
        }
        return personaService.obtenerPorIdentificador(id).orElse(null);
    }

    private String obtenerIdSeleccionado(JTable tabla, DefaultTableModel model) {
        return obtenerIdSeleccionado(tabla, model, 0);
    }

    private String obtenerIdSeleccionado(JTable tabla, DefaultTableModel model, int columnaId) {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            return null;
        }
        int modelRow = tabla.convertRowIndexToModel(fila);
        Object valor = model.getValueAt(modelRow, columnaId);
        return valor == null ? null : valor.toString();
    }

    private void recargarTodo() {
        recargarTodas();
        recargarClientes();
        recargarGuias();
        recargarMedicos();
    }

    private void recargarTodas() {
        if (modelTodas == null) {
            return;
        }
        modelTodas.setRowCount(0);
        for (Persona persona : personaService.listarTodas()) {
            modelTodas.addRow(new Object[]{
                persona.getTipoPersona(),
                persona.getIdentificador(),
                persona.getName(),
                persona.getLastname(),
                persona.getResumen()
            });
        }
    }

    private void recargarClientes() {
        if (modelClientes == null) {
            return;
        }
        modelClientes.setRowCount(0);
        for (Cliente c : clienteService.listar()) {
            modelClientes.addRow(new Object[]{
                c.getId_cliente(),
                c.getName(),
                c.getLastname(),
                c.getLevel(),
                c.getPhone_numer()
            });
        }
    }

    private void recargarGuias() {
        if (modelGuias == null) {
            return;
        }
        modelGuias.setRowCount(0);
        for (Guia g : trabajadorService.listarGuias()) {
            modelGuias.addRow(new Object[]{
                g.getId_guia(),
                g.getName(),
                g.getLastname(),
                g.getTitulacion(),
                g.isTeacher() ? "Si" : "No"
            });
        }
    }

    private void recargarMedicos() {
        if (modelMedicos == null) {
            return;
        }
        modelMedicos.setRowCount(0);
        for (Medico m : trabajadorService.listarMedicos()) {
            modelMedicos.addRow(new Object[]{
                m.getId_medico(),
                m.getName(),
                m.getLastname(),
                m.getMedical_speciality(),
                m.getMedical_license_number()
            });
        }
    }

    private void cargarCombosAsignar(JComboBox<ExpedicionItem> comboExpedicion,
            JComboBox<GuiaItem> comboGuia, JComboBox<MedicoItem> comboMedico) {
        comboExpedicion.removeAllItems();
        comboGuia.removeAllItems();
        comboMedico.removeAllItems();
        for (Expedicion exp : expedicionService.listar()) {
            comboExpedicion.addItem(new ExpedicionItem(exp.getId_expedicion()));
        }
        for (Guia guia : trabajadorService.listarGuias()) {
            comboGuia.addItem(new GuiaItem(guia.getId_guia(), guia.getName(), guia.getLastname()));
        }
        for (Medico medico : trabajadorService.listarMedicos()) {
            comboMedico.addItem(new MedicoItem(medico.getId_medico(), medico.getName(), medico.getLastname()));
        }
    }

    private record ExpedicionItem(String id) {
        @Override
        public String toString() {
            return id;
        }
    }

    private record GuiaItem(String id, String nombre, String apellido) {
        @Override
        public String toString() {
            return id + " - " + nombre + " " + apellido;
        }
    }

    private record MedicoItem(String id, String nombre, String apellido) {
        @Override
        public String toString() {
            return id + " - Dr. " + nombre + " " + apellido;
        }
    }
}
