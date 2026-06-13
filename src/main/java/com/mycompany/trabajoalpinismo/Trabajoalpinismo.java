/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajoalpinismo;

import com.mycompany.trabajoalpinismo.DAOs.DatosIniciales;
import com.mycompany.trabajoalpinismo.console.ControladorConsola;

/**
 *
 * @author josei
 */
public class Trabajoalpinismo {

    public static void main(String[] args) {
        DatosIniciales.cargar();
        new ControladorConsola().iniciar();
    }
}
