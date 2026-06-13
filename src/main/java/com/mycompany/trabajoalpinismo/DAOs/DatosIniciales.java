/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.DAOs;

import com.mycompany.trabajoalpinismo.models.Cliente;
import com.mycompany.trabajoalpinismo.models.Curso;
import com.mycompany.trabajoalpinismo.models.Enums.Especialidad;
import com.mycompany.trabajoalpinismo.models.Enums.EspecialidadMedica;
import com.mycompany.trabajoalpinismo.models.Enums.Genero;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import com.mycompany.trabajoalpinismo.models.Expedicion;
import com.mycompany.trabajoalpinismo.models.Guia;
import com.mycompany.trabajoalpinismo.models.Medico;
import com.mycompany.trabajoalpinismo.models.Montaña;
import com.mycompany.trabajoalpinismo.models.Participacion;
import com.mycompany.trabajoalpinismo.models.Ruta;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class DatosIniciales {

    private static boolean cargado = false;

    private DatosIniciales() {
    }

    public static void cargar() {
        if (cargado) {
            return;
        }
        cargarMontanas();
        cargarTrabajadores();
        cargarClientes();
        cargarRutas();
        cargarCursos();
        cargarExpediciones();
        cargarParticipaciones();
        cargado = true;
    }

    private static Date fecha(int año, int mes, int dia) {
        return new GregorianCalendar(año, mes - 1, dia).getTime();
    }

    private static void cargarMontanas() {
        MontañaDAO dao = MontañaDAO.getInstance();
        dao.insertar(new Montaña("M001", "Aneto", 3404f, 4));
        dao.insertar(new Montaña("M002", "Montserrat", 1236f, 8));
        dao.insertar(new Montaña("M003", "Pica d'Estats", 3143f, 3));
    }

    private static void cargarTrabajadores() {
        TrabajadorDAO dao = TrabajadorDAO.getInstance();

        Guia guia1 = new Guia("T001", "G001", "UIAGM",
                "SS-100001", fecha(2018, 3, 1), Optional.empty(),
                Especialidad.HIGH_ALTITUDE_MOUNTAINEERING,
                "Carlos", "Garcia", Genero.MASCULINO, "600111001", 38, Nivel.EXPERTO);
        guia1.setTeacher(true);
        dao.insertar(guia1);

        Guia guia2 = new Guia("T002", "G002", "Tecnico Esportiu Especialitzat",
                "SS-100002", fecha(2019, 6, 15), Optional.empty(),
                Especialidad.ROCK_CLIMBING,
                "Maria", "Puig", Genero.FEMENINO, "600111002", 32, Nivel.ALTO);
        guia2.setTeacher(true);
        dao.insertar(guia2);

        dao.insertar(new Medico("T003", "M001", "COL-45001",
                EspecialidadMedica.WILDERNESS_MEDICINE,
                "SS-200001", fecha(2017, 1, 10), Optional.empty(),
                Especialidad.MOUNTAIN_RESCUE,
                "Joan", "Marti", Genero.MASCULINO, "600222001", 45, Nivel.EXPERTO));

        dao.insertar(new Medico("T004", "M002", "COL-45002",
                EspecialidadMedica.HIGH_ALTITUDE_MEDICINE,
                "SS-200002", fecha(2020, 9, 1), Optional.empty(),
                Especialidad.MOUNTAIN_RESCUE,
                "Ana", "Soler", Genero.FEMENINO, "600222002", 41, Nivel.ALTO));
    }

    private static void cargarClientes() {
        ClienteDAO dao = ClienteDAO.getInstance();
        dao.insertar(new Cliente("C001", "Pere", "Lopez", Genero.MASCULINO, "611333001", 28, Nivel.INTERMEDIO));
        dao.insertar(new Cliente("C002", "Laura", "Vidal", Genero.FEMENINO, "611333002", 24, Nivel.BASICO));
        dao.insertar(new Cliente("C003", "Marc", "Roca", Genero.MASCULINO, "611333003", 35, Nivel.ALTO));
        dao.insertar(new Cliente("C004", "Elena", "Mas", Genero.FEMENINO, "611333004", 30, Nivel.PRICIPIANTE));
    }

    private static void cargarRutas() {
        RutaDAO dao = RutaDAO.getInstance();
        dao.insertar(new Ruta("R001", "Via normal Aneto", Nivel.ALTO, "M001"));
        dao.insertar(new Ruta("R002", "Portillon superior", Nivel.EXPERTO, "M001"));
        dao.insertar(new Ruta("R003", "Sant Jeroni", Nivel.INTERMEDIO, "M002"));
        dao.insertar(new Ruta("R004", "Estany Negre", Nivel.BASICO, "M003"));
        dao.insertar(new Ruta("R005", "Agulles traverse", Nivel.ALTO, "M002"));
    }

    private static void cargarCursos() {
        CursoDAO dao = CursoDAO.getInstance();
        dao.insertar(new Curso("CU001", "Iniciacion al alpinismo", 20, Nivel.PRICIPIANTE, "G001"));
        dao.insertar(new Curso("CU002", "Tecnica de roca", 30, Nivel.INTERMEDIO, "G002"));
        dao.insertar(new Curso("CU003", "Alta montana", 40, Nivel.ALTO, "G001"));
        dao.insertar(new Curso("CU004", "Nivologia basica", 15, Nivel.BASICO, "G002"));
    }

    private static void cargarExpediciones() {
        ExpedicionDAO dao = ExpedicionDAO.getInstance();
        dao.insertar(new Expedicion("E001", fecha(2025, 7, 10), fecha(2025, 7, 14), "R001", "G001", "M001"));
        dao.insertar(new Expedicion("E002", fecha(2025, 8, 5), fecha(2025, 8, 7), "R003", "G002", "M001"));
        dao.insertar(new Expedicion("E003", fecha(2025, 9, 12), fecha(2025, 9, 15), "R004", "G001", "M002"));
        dao.insertar(new Expedicion("E004", fecha(2025, 10, 1), fecha(2025, 10, 5), "R002", "G001", "M002"));
    }

    private static void cargarParticipaciones() {
        ParticipacionDAO dao = ParticipacionDAO.getInstance();
        dao.insertar(new Participacion("E001", "C001", true, "2025-05-10", true));
        dao.insertar(new Participacion("E001", "C003", false, "2025-05-12", true));
        dao.insertar(new Participacion("E002", "C002", true, "2025-06-01", true));
        dao.insertar(new Participacion("E002", "C004", false, "2025-06-03", false));
        dao.insertar(new Participacion("E003", "C001", true, "2025-07-20", true));
        dao.insertar(new Participacion("E003", "C002", true, "2025-07-22", true));
        dao.insertar(new Participacion("E004", "C003", false, "2025-08-15", true));
    }
}
