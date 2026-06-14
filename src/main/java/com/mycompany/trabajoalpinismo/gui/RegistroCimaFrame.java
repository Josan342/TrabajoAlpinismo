package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Participacion;
import com.mycompany.trabajoalpinismo.services.ParticipacionService;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class RegistroCimaFrame extends JFrame {

    private final ParticipacionService participacionService = ParticipacionService.getInstance();

    public RegistroCimaFrame(JFrame parent) {
        setTitle("Registro de cima y asistencia");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(720, 520));
        setLocationRelativeTo(parent);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Registrar cima / asistencia", crearTabRegistro());
        tabs.addTab("Historial de cimas", crearTabHistorial());

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(tabs, BorderLayout.CENTER);
        panel.add(VentanaUtil.crearPanelInferior(this), BorderLayout.SOUTH);

        getContentPane().add(panel);
        pack();
    }

    private JPanel crearTabRegistro() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JComboBox<ParticipacionItem> comboParticipacion = new JComboBox<>();
        cargarParticipaciones(comboParticipacion);
        JCheckBox checkCima = new JCheckBox("Cima completada");
        JCheckBox checkAsistencia = new JCheckBox("Asistio a la expedicion");

        comboParticipacion.addActionListener(e -> {
            ParticipacionItem item = (ParticipacionItem) comboParticipacion.getSelectedItem();
            if (item != null) {
                participacionService.obtener(item.idExpedicion, item.idCliente).ifPresent(p -> {
                    checkCima.setSelected(p.isCima_completada());
                    checkAsistencia.setSelected(p.isAsistencia());
                });
            }
        });
        if (comboParticipacion.getItemCount() > 0) {
            comboParticipacion.setSelectedIndex(0);
        }

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Participacion:"), gbc);
        gbc.gridx = 1;
        panel.add(comboParticipacion, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        panel.add(checkCima, gbc);

        gbc.gridy = 2;
        panel.add(checkAsistencia, gbc);

        JButton guardarCima = new JButton("Guardar cima");
        guardarCima.addActionListener(e -> guardarRegistro(comboParticipacion, checkCima, checkAsistencia, true));

        JButton guardarAsistencia = new JButton("Guardar asistencia");
        guardarAsistencia.addActionListener(e -> guardarRegistro(comboParticipacion, checkCima, checkAsistencia, false));

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(guardarCima);
        botones.add(guardarAsistencia);

        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(botones, gbc);

        return panel;
    }

    private JPanel crearTabHistorial() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<ClienteItem> comboCliente = new JComboBox<>();
        for (String id : participacionService.listar().stream()
                .map(Participacion::getId_cliente).distinct().toList()) {
            comboCliente.addItem(new ClienteItem(id));
        }
        JButton consultar = new JButton("Consultar");

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Expedicion", "Fecha inscripcion"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        consultar.addActionListener(e -> {
            model.setRowCount(0);
            ClienteItem item = (ClienteItem) comboCliente.getSelectedItem();
            if (item == null) {
                return;
            }
            List<Participacion> cimas = participacionService.listarCimasCompletadasPorCliente(item.id);
            if (cimas.isEmpty()) {
                GuiUtil.mostrarExito(this, "Este cliente no tiene cimas completadas registradas.");
            }
            for (Participacion p : cimas) {
                model.addRow(new Object[]{p.getId_expedicion(), p.getFecha_inscripcion()});
            }
        });

        superior.add(new JLabel("Cliente:"));
        superior.add(comboCliente);
        superior.add(consultar);

        panel.add(superior, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        return panel;
    }

    private void guardarRegistro(JComboBox<ParticipacionItem> combo,
            JCheckBox checkCima, JCheckBox checkAsistencia, boolean soloCima) {
        ParticipacionItem item = (ParticipacionItem) combo.getSelectedItem();
        if (item == null) {
            GuiUtil.mostrarError(this, "Seleccione una participacion.");
            return;
        }
        boolean ok;
        if (soloCima) {
            ok = participacionService.registrarCima(item.idExpedicion, item.idCliente, checkCima.isSelected());
        } else {
            ok = participacionService.registrarAsistencia(item.idExpedicion, item.idCliente, checkAsistencia.isSelected());
        }
        if (ok) {
            GuiUtil.mostrarExito(this, soloCima ? "Registro de cima actualizado." : "Asistencia actualizada.");
        } else {
            GuiUtil.mostrarError(this, "No se pudo registrar. Verifique la participacion.");
        }
    }

    private void cargarParticipaciones(JComboBox<ParticipacionItem> combo) {
        for (Participacion p : participacionService.listar()) {
            combo.addItem(new ParticipacionItem(p.getId_expedicion(), p.getId_cliente()));
        }
    }

    private record ParticipacionItem(String idExpedicion, String idCliente) {
        @Override
        public String toString() {
            return idExpedicion + " / " + idCliente;
        }
    }

    private record ClienteItem(String id) {
        @Override
        public String toString() {
            return id;
        }
    }
}
