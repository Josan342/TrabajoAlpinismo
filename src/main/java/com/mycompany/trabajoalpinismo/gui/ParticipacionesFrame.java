package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Cliente;
import com.mycompany.trabajoalpinismo.models.Expedicion;
import com.mycompany.trabajoalpinismo.models.Participacion;
import com.mycompany.trabajoalpinismo.services.ClienteService;
import com.mycompany.trabajoalpinismo.services.ExpedicionService;
import com.mycompany.trabajoalpinismo.services.ParticipacionService;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class ParticipacionesFrame extends JFrame {

    private final ParticipacionService participacionService = ParticipacionService.getInstance();
    private final ExpedicionService expedicionService = ExpedicionService.getInstance();
    private final ClienteService clienteService = ClienteService.getInstance();

    private DefaultTableModel modelParticipaciones;
    private DefaultTableModel modelParticipantes;
    private JTable tablaParticipaciones;
    private JComboBox<ExpedicionItem> comboExpedicionConsulta;

    public ParticipacionesFrame(JFrame parent) {
        setTitle("Gestion de participaciones de clientes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(780, 520));
        setLocationRelativeTo(parent);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Todas las participaciones", crearTabListado());
        tabs.addTab("Inscribir cliente", crearTabInscribir());
        tabs.addTab("Participantes por expedicion", crearTabParticipantes());

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(tabs, BorderLayout.CENTER);
        panel.add(VentanaUtil.crearPanelInferior(this), BorderLayout.SOUTH);

        getContentPane().add(panel);
        pack();
    }

    private JPanel crearTabListado() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        modelParticipaciones = new DefaultTableModel(
                new String[]{"Expedicion", "Cliente", "Cima", "Asistencia", "Inscripcion"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaParticipaciones = new JTable(modelParticipaciones);
        tablaParticipaciones.setAutoCreateRowSorter(true);
        recargarParticipaciones();

        JButton eliminar = new JButton("Eliminar seleccionada");
        eliminar.addActionListener(e -> eliminarParticipacion());

        JPanel inferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        inferior.add(eliminar);

        panel.add(new JScrollPane(tablaParticipaciones), BorderLayout.CENTER);
        panel.add(inferior, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearTabInscribir() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JComboBox<ExpedicionItem> comboExpedicion = new JComboBox<>();
        JComboBox<ClienteItem> comboCliente = new JComboBox<>();
        cargarComboExpediciones(comboExpedicion);
        cargarComboClientes(comboCliente);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Expedicion:"), gbc);
        gbc.gridx = 1;
        panel.add(comboExpedicion, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1;
        panel.add(comboCliente, gbc);

        JButton inscribir = new JButton("Inscribir");
        inscribir.addActionListener(e -> {
            ExpedicionItem exp = (ExpedicionItem) comboExpedicion.getSelectedItem();
            ClienteItem cli = (ClienteItem) comboCliente.getSelectedItem();
            if (exp == null || cli == null) {
                GuiUtil.mostrarError(this, "Seleccione expedicion y cliente.");
                return;
            }
            Participacion participacion = new Participacion(exp.id, cli.id);
            if (participacionService.crear(participacion)) {
                GuiUtil.mostrarExito(this, "Cliente inscrito correctamente.");
                recargarParticipaciones();
                recargarParticipantes();
            } else {
                GuiUtil.mostrarError(this, "No se pudo inscribir. Verifique los IDs o si ya existe.");
            }
        });

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(inscribir, gbc);
        return panel;
    }

    private JPanel crearTabParticipantes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        comboExpedicionConsulta = new JComboBox<>();
        cargarComboExpediciones(comboExpedicionConsulta);
        JButton consultar = new JButton("Consultar");
        consultar.addActionListener(e -> recargarParticipantes());

        modelParticipantes = new DefaultTableModel(new String[]{"ID", "Nombre", "Apellido"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        superior.add(new JLabel("Expedicion:"));
        superior.add(comboExpedicionConsulta);
        superior.add(consultar);

        panel.add(superior, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(modelParticipantes)), BorderLayout.CENTER);
        return panel;
    }

    private void eliminarParticipacion() {
        int fila = tablaParticipaciones.getSelectedRow();
        if (fila < 0) {
            GuiUtil.mostrarError(this, "Seleccione una participacion de la tabla.");
            return;
        }
        int modelRow = tablaParticipaciones.convertRowIndexToModel(fila);
        String idExpedicion = (String) modelParticipaciones.getValueAt(modelRow, 0);
        String idCliente = (String) modelParticipaciones.getValueAt(modelRow, 1);
        if (!GuiUtil.confirmar(this, "Eliminar participacion de " + idCliente + " en " + idExpedicion + "?")) {
            return;
        }
        if (participacionService.eliminar(idExpedicion, idCliente)) {
            GuiUtil.mostrarExito(this, "Participacion eliminada.");
            recargarParticipaciones();
            recargarParticipantes();
        } else {
            GuiUtil.mostrarError(this, "No se pudo eliminar la participacion.");
        }
    }

    private void recargarParticipaciones() {
        if (modelParticipaciones == null) {
            return;
        }
        modelParticipaciones.setRowCount(0);
        for (Participacion p : participacionService.listar()) {
            modelParticipaciones.addRow(new Object[]{
                p.getId_expedicion(),
                p.getId_cliente(),
                p.isCima_completada() ? "Si" : "No",
                p.isAsistencia() ? "Si" : "No",
                p.getFecha_inscripcion()
            });
        }
    }

    private void recargarParticipantes() {
        if (modelParticipantes == null || comboExpedicionConsulta == null) {
            return;
        }
        modelParticipantes.setRowCount(0);
        ExpedicionItem item = (ExpedicionItem) comboExpedicionConsulta.getSelectedItem();
        if (item == null) {
            return;
        }
        List<Cliente> clientes = participacionService.listarClientesDeExpedicion(item.id);
        for (Cliente c : clientes) {
            modelParticipantes.addRow(new Object[]{c.getId_cliente(), c.getName(), c.getLastname()});
        }
    }

    private void cargarComboExpediciones(JComboBox<ExpedicionItem> combo) {
        combo.removeAllItems();
        for (Expedicion exp : expedicionService.listar()) {
            combo.addItem(new ExpedicionItem(exp.getId_expedicion()));
        }
    }

    private void cargarComboClientes(JComboBox<ClienteItem> combo) {
        combo.removeAllItems();
        for (Cliente c : clienteService.listar()) {
            combo.addItem(new ClienteItem(c.getId_cliente(), c.getName(), c.getLastname()));
        }
    }

    private record ExpedicionItem(String id) {
        @Override
        public String toString() {
            return id;
        }
    }

    private record ClienteItem(String id, String nombre, String apellido) {
        @Override
        public String toString() {
            return id + " - " + nombre + " " + apellido;
        }
    }
}
