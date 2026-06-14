package com.mycompany.trabajoalpinismo.gui;

import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public final class GuiUtil {

    public static final SimpleDateFormat FORMATO_FECHA = new SimpleDateFormat("yyyy-MM-dd");

    private GuiUtil() {
    }

    public static void aplicarLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
    }

    public static void mostrarExito(java.awt.Component parent, String mensaje) {
        JOptionPane.showMessageDialog(parent, mensaje, "OK", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void mostrarError(java.awt.Component parent, String mensaje) {
        JOptionPane.showMessageDialog(parent, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmar(java.awt.Component parent, String mensaje) {
        return JOptionPane.showConfirmDialog(parent, mensaje, "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public static String formatearFecha(Date fecha) {
        return fecha == null ? "" : FORMATO_FECHA.format(fecha);
    }
}
