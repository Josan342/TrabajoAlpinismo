package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.models.Montaña;
import com.mycompany.trabajoalpinismo.models.Ruta;
import com.mycompany.trabajoalpinismo.services.MontañaService;
import com.mycompany.trabajoalpinismo.services.RutaService;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class CatalogoFrame extends JFrame {

    private final MontañaService montanaService = MontañaService.getInstance();
    private final RutaService rutaService = RutaService.getInstance();

    public CatalogoFrame(JFrame parent) {
        setTitle("Catalogo de excursiones por montana y dificultad");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(700, 450));
        setLocationRelativeTo(parent);

        JTabbedPane tabsMontana = new JTabbedPane();
        List<Montaña> montanas = montanaService.listar();

        if (montanas.isEmpty()) {
            tabsMontana.addTab("Sin montanas", crearTablaVacia());
        } else {
            for (Montaña montana : montanas) {
                tabsMontana.addTab(montana.getName(), crearPanelMontana(montana));
            }
        }

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(tabsMontana, BorderLayout.CENTER);
        panel.add(VentanaUtil.crearPanelInferior(this), BorderLayout.SOUTH);

        getContentPane().add(panel);
        pack();
    }

    private JPanel crearPanelMontana(Montaña montana) {
        JTabbedPane tabsDificultad = new JTabbedPane();
        boolean hayRutas = false;

        for (Nivel nivel : Nivel.values()) {
            List<Ruta> rutas = rutaService.listarPorMontanaYDificultad(montana.getId_montana(), nivel);
            if (!rutas.isEmpty()) {
                hayRutas = true;
                tabsDificultad.addTab(nivel.toString(), crearTablaRutas(rutas));
            }
        }

        JPanel panel = new JPanel(new BorderLayout());
        if (!hayRutas) {
            panel.add(crearTablaVacia(), BorderLayout.CENTER);
        } else {
            panel.add(tabsDificultad, BorderLayout.CENTER);
        }
        return panel;
    }

    private JScrollPane crearTablaRutas(List<Ruta> rutas) {
        String[] columnas = {"ID", "Nombre", "Dificultad", "Montana"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Ruta ruta : rutas) {
            montanaService.obtenerPorId(ruta.getId_montana())
                    .ifPresentOrElse(
                            m -> model.addRow(new Object[]{
                                ruta.getId_ruta(),
                                ruta.getName(),
                                ruta.getDificultad(),
                                m.getName()
                            }),
                            () -> model.addRow(new Object[]{
                                ruta.getId_ruta(),
                                ruta.getName(),
                                ruta.getDificultad(),
                                ruta.getId_montana()
                            }));
        }
        JTable tabla = new JTable(model);
        tabla.setAutoCreateRowSorter(true);
        return new JScrollPane(tabla);
    }

    private JScrollPane crearTablaVacia() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Mensaje"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        model.addRow(new Object[]{"No hay rutas registradas."});
        return new JScrollPane(new JTable(model));
    }
}
