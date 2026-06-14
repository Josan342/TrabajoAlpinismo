package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Expedicion;
import com.mycompany.trabajoalpinismo.models.Montaña;
import com.mycompany.trabajoalpinismo.services.ExpedicionService;
import com.mycompany.trabajoalpinismo.services.MontañaService;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class ExpedicionesFrame extends JFrame {

    private final ExpedicionService expedicionService = ExpedicionService.getInstance();
    private final MontañaService montanaService = MontañaService.getInstance();

    private DefaultTableModel modelTodas;
    private JTable tablaTodas;

    public ExpedicionesFrame(JFrame parent) {
        setTitle("Mantenimiento del catalogo de expediciones");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(820, 520));
        setLocationRelativeTo(parent);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Por montana", crearTabPorMontana());
        tabs.addTab("Todas (CRUD)", crearTabCrud());

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(tabs, BorderLayout.CENTER);
        panel.add(VentanaUtil.crearPanelInferior(this), BorderLayout.SOUTH);

        getContentPane().add(panel);
        pack();
    }

    private JPanel crearTabPorMontana() {
        JPanel panel = new JPanel(new BorderLayout());
        JTabbedPane tabsMontana = new JTabbedPane();
        Map<String, List<Expedicion>> agrupadas = expedicionService.listarAgrupadasPorMontana();

        if (agrupadas.isEmpty()) {
            tabsMontana.addTab("Sin datos", crearTablaExpediciones(List.of()));
        } else {
            agrupadas.forEach((idMontana, expediciones) -> {
                String nombre = montanaService.obtenerPorId(idMontana)
                        .map(Montaña::getName)
                        .orElse(idMontana);
                tabsMontana.addTab(nombre, crearTablaExpediciones(expediciones));
            });
        }

        panel.add(tabsMontana, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearTabCrud() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        modelTodas = new DefaultTableModel(
                new String[]{"ID", "Inicio", "Fin", "Ruta", "Guia", "Medico"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaTodas = new JTable(modelTodas);
        tablaTodas.setAutoCreateRowSorter(true);
        recargarTabla();

        JButton crear = new JButton("Nueva");
        crear.addActionListener(e -> new ExpedicionDialog(this, null, this::recargarTabla).setVisible(true));

        JButton editar = new JButton("Editar");
        editar.addActionListener(e -> editarSeleccionada());

        JButton eliminar = new JButton("Eliminar");
        eliminar.addActionListener(e -> eliminarSeleccionada());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(crear);
        botones.add(editar);
        botones.add(eliminar);

        panel.add(new JScrollPane(tablaTodas), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private JScrollPane crearTablaExpediciones(List<Expedicion> expediciones) {
        String[] columnas = {"ID", "Inicio", "Fin", "Ruta", "Guia", "Medico"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Expedicion e : expediciones) {
            model.addRow(filaExpedicion(e));
        }
        JTable tabla = new JTable(model);
        tabla.setAutoCreateRowSorter(true);
        return new JScrollPane(tabla);
    }

    private void recargarTabla() {
        modelTodas.setRowCount(0);
        for (Expedicion e : expedicionService.listar()) {
            modelTodas.addRow(filaExpedicion(e));
        }
    }

    private Object[] filaExpedicion(Expedicion e) {
        return new Object[]{
            e.getId_expedicion(),
            GuiUtil.formatearFecha(e.getFecha_inicio()),
            GuiUtil.formatearFecha(e.getFecha_fin()),
            e.getId_ruta(),
            e.getId_guia(),
            e.getId_medico()
        };
    }

    private void editarSeleccionada() {
        Optional<Expedicion> expedicion = obtenerSeleccionada();
        if (expedicion.isEmpty()) {
            GuiUtil.mostrarError(this, "Seleccione una expedicion de la tabla.");
            return;
        }
        new ExpedicionDialog(this, expedicion.get(), this::recargarTabla).setVisible(true);
    }

    private void eliminarSeleccionada() {
        Optional<Expedicion> expedicion = obtenerSeleccionada();
        if (expedicion.isEmpty()) {
            GuiUtil.mostrarError(this, "Seleccione una expedicion de la tabla.");
            return;
        }
        String id = expedicion.get().getId_expedicion();
        if (!GuiUtil.confirmar(this, "Eliminar expedicion " + id + "?")) {
            return;
        }
        if (expedicionService.eliminar(id)) {
            GuiUtil.mostrarExito(this, "Expedicion eliminada.");
            recargarTabla();
        } else {
            GuiUtil.mostrarError(this, "No se pudo eliminar la expedicion.");
        }
    }

    private Optional<Expedicion> obtenerSeleccionada() {
        int fila = tablaTodas.getSelectedRow();
        if (fila < 0) {
            return Optional.empty();
        }
        int modelRow = tablaTodas.convertRowIndexToModel(fila);
        String id = (String) modelTodas.getValueAt(modelRow, 0);
        return expedicionService.obtenerPorId(id);
    }
}
