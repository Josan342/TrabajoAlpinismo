/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.console;

import java.util.Scanner;

/**
 *
 * @author josei
 */
public class VistaConsola {

    private final Scanner scanner;

    public VistaConsola() {
        scanner = new Scanner(System.in);
    }

    public void mostrarTitulo(String titulo) {
        System.out.println();
        System.out.println("=".repeat(50));
        System.out.println(titulo);
        System.out.println("=".repeat(50));
    }

    public void mostrarMenuPrincipal() {
        mostrarTitulo("Centro Excursionista Carlemany");
        System.out.println("1. Programas de formacion por dificultad");
        System.out.println("2. Catalogo de excursiones por montana y dificultad");
        System.out.println("3. Gestion de empleados en expediciones");
        System.out.println("4. Gestion de participaciones de clientes");
        System.out.println("5. Registro de cima y asistencia");
        System.out.println("6. Mantener catalogo de expediciones");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    public int leerEntero() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Entrada no valida. Introduzca un numero: ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public String leerLinea(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public boolean leerBoolean(String mensaje) {
        while (true) {
            String entrada = leerLinea(mensaje + " (1=Si, 0=No): ");
            if ("1".equals(entrada)) {
                return true;
            }
            if ("0".equals(entrada)) {
                return false;
            }
            System.out.println("Opcion no valida. Use 1 o 0.");
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        System.out.println("[ERROR] " + mensaje);
    }

    public void mostrarExito(String mensaje) {
        System.out.println("[OK] " + mensaje);
    }

    public void pausar() {
        leerLinea("Pulse Enter para continuar...");
    }
}
