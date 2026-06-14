package com.mycompany.trabajoalpinismo.gui;

import com.mycompany.trabajoalpinismo.models.Curso;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.services.CursoService;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class FormacionFrame extends JFrame {

    private final CursoService cursoService = CursoService.getInstance();

    public FormacionFrame(JFrame parent) {
        setTitle("Programas de formacion por dificultad");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(650, 400));
        setLocationRelativeTo(parent);

        JTabbedPane tabs = new JTabbedPane();
        Map<Nivel, List<Curso>> cursos = cursoService.listarAgrupadosPorDificultad();

        if (cursos.isEmpty()) {
            tabs.addTab("Sin datos", crearTabla(List.of()));
        } else {
            cursos.forEach((nivel, lista) -> tabs.addTab(nivel.toString(), crearTabla(lista)));
        }

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(tabs, BorderLayout.CENTER);
        panel.add(VentanaUtil.crearPanelInferior(this), BorderLayout.SOUTH);

        getContentPane().add(panel);
        pack();
    }

    private JScrollPane crearTabla(List<Curso> cursos) {
        String[] columnas = {"ID", "Nombre", "Duracion (h)", "Guia"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Curso curso : cursos) {
            model.addRow(new Object[]{
                curso.getId_curso(),
                curso.getName(),
                curso.getDuracion(),
                curso.getId_guia()
            });
        }
        JTable tabla = new JTable(model);
        tabla.setAutoCreateRowSorter(true);
        return new JScrollPane(tabla);
    }
}
