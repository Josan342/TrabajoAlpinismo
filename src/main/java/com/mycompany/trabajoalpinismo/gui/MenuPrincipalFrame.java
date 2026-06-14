package com.mycompany.trabajoalpinismo.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class MenuPrincipalFrame extends JFrame {

    public MenuPrincipalFrame() {
        setTitle("Centro Excursionista Carlemany");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(520, 480));
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Centro Excursionista Carlemany", SwingConstants.CENTER);
        titulo.setBorder(new EmptyBorder(20, 10, 10, 10));

        JPanel panelBotones = new JPanel(new GridLayout(7, 1, 10, 10));
        panelBotones.setBorder(new EmptyBorder(10, 40, 30, 40));

        panelBotones.add(crearBoton("1. Programas de formacion por dificultad",
                () -> new FormacionFrame(this).setVisible(true)));
        panelBotones.add(crearBoton("2. Catalogo de excursiones por montana y dificultad",
                () -> new CatalogoFrame(this).setVisible(true)));
        panelBotones.add(crearBoton("3. Gestion de personas (clientes y empleados)",
                () -> new PersonasFrame(this).setVisible(true)));
        panelBotones.add(crearBoton("4. Gestion de participaciones de clientes",
                () -> new ParticipacionesFrame(this).setVisible(true)));
        panelBotones.add(crearBoton("5. Registro de cima y asistencia",
                () -> new RegistroCimaFrame(this).setVisible(true)));
        panelBotones.add(crearBoton("6. Mantener catalogo de expediciones",
                () -> new ExpedicionesFrame(this).setVisible(true)));
        panelBotones.add(crearBoton("0. Salir", () -> System.exit(0)));

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(titulo, BorderLayout.NORTH);
        getContentPane().add(panelBotones, BorderLayout.CENTER);
        pack();
    }

    private JButton crearBoton(String texto, Runnable accion) {
        JButton boton = new JButton(texto);
        boton.addActionListener(e -> accion.run());
        return boton;
    }
}
