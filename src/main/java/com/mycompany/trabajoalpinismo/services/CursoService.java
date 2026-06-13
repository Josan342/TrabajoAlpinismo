/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.services;

import com.mycompany.trabajoalpinismo.DAOs.CursoDAO;
import com.mycompany.trabajoalpinismo.models.Curso;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 *
 * @author josei
 */
public class CursoService {

    private static CursoService instancia;
    private final CursoDAO cursoDAO;

    private CursoService() {
        cursoDAO = CursoDAO.getInstance();
    }

    public static CursoService getInstance() {
        if (instancia == null) {
            instancia = new CursoService();
        }
        return instancia;
    }

    public boolean crear(Curso curso) {
        if (curso == null || curso.getId_curso() == null || curso.getId_curso().isBlank()) {
            return false;
        }
        if (cursoDAO.buscarPorId(curso.getId_curso()).isPresent()) {
            return false;
        }
        if (curso.getId_guia() != null && !curso.getId_guia().isBlank()
                && TrabajadorService.getInstance().buscarGuiaPorId(curso.getId_guia()).isEmpty()) {
            return false;
        }
        cursoDAO.insertar(curso);
        return true;
    }

    public Optional<Curso> obtenerPorId(String id_curso) {
        if (id_curso == null || id_curso.isBlank()) {
            return Optional.empty();
        }
        return cursoDAO.buscarPorId(id_curso);
    }

    public List<Curso> listarPorDificultad(Nivel dificultad) {
        if (dificultad == null) {
            return List.of();
        }
        return cursoDAO.listarPorDificultad(dificultad);
    }

    public Map<Nivel, List<Curso>> listarAgrupadosPorDificultad() {
        Map<Nivel, List<Curso>> agrupados = new LinkedHashMap<>();
        for (Nivel nivel : Nivel.values()) {
            List<Curso> cursos = listarPorDificultad(nivel);
            if (!cursos.isEmpty()) {
                agrupados.put(nivel, cursos);
            }
        }
        return agrupados;
    }

    public List<Curso> listarPorGuia(String id_guia) {
        if (id_guia == null || id_guia.isBlank()) {
            return List.of();
        }
        return cursoDAO.listarPorGuia(id_guia);
    }

    public List<Curso> listar() {
        return cursoDAO.listar();
    }

    public boolean actualizar(Curso curso) {
        if (curso == null || curso.getId_curso() == null || curso.getId_curso().isBlank()) {
            return false;
        }
        if (cursoDAO.buscarPorId(curso.getId_curso()).isEmpty()) {
            return false;
        }
        if (curso.getId_guia() != null && !curso.getId_guia().isBlank()
                && TrabajadorService.getInstance().buscarGuiaPorId(curso.getId_guia()).isEmpty()) {
            return false;
        }
        return cursoDAO.actualizar(curso);
    }

    public boolean eliminar(String id_curso) {
        if (id_curso == null || id_curso.isBlank()) {
            return false;
        }
        return cursoDAO.eliminarPorId(id_curso);
    }
}
