package com.mycompany.trabajoalpinismo.gui;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

final class VentanaUtil {

    private VentanaUtil() {
    }

    static JPanel crearPanelInferior(JFrame ventana) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cerrar = new JButton("Cerrar");
        cerrar.addActionListener(e -> ventana.dispose());
        panel.add(cerrar);
        return panel;
    }
}
