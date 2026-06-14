/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajoalpinismo;

import com.mycompany.trabajoalpinismo.DAOs.DatosIniciales;
import com.mycompany.trabajoalpinismo.gui.GuiUtil;
import com.mycompany.trabajoalpinismo.gui.MenuPrincipalFrame;
import javax.swing.SwingUtilities;

/**
 *
 * @author josei
 */
public class Trabajoalpinismo {

    public static void main(String[] args) {
        DatosIniciales.cargar();
        GuiUtil.aplicarLookAndFeel();
        SwingUtilities.invokeLater(() -> new MenuPrincipalFrame().setVisible(true));
    }
}
