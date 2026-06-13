/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajoalpinismo.DAOs;

import com.mycompany.trabajoalpinismo.models.Curso;
import com.mycompany.trabajoalpinismo.models.Enums.Nivel;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 *
 * @author josei
 */
public class CursoDAO {

    private static CursoDAO instancia;
    private final ArrayList<Curso> cursos;

    private CursoDAO() {
        cursos = new ArrayList<>();
    }

    public static CursoDAO getInstance() {
        if (instancia == null) {
            instancia = new CursoDAO();
        }
        return instancia;
    }

    public void insertar(Curso curso) {
        cursos.add(curso);
    }

    public Optional<Curso> buscarPorId(String id_curso) {
        return cursos.stream()
                .filter(c -> c.getId_curso().equals(id_curso))
                .findFirst();
    }

    public List<Curso> listarPorDificultad(Nivel dificultad) {
        return cursos.stream()
                .filter(c -> c.getDificultad() == dificultad)
                .collect(Collectors.toList());
    }

    public List<Curso> listarPorGuia(String id_guia) {
        return cursos.stream()
                .filter(c -> c.getId_guia().equals(id_guia))
                .collect(Collectors.toList());
    }

    public List<Curso> listar() {
        return new ArrayList<>(cursos);
    }

    public boolean actualizar(Curso curso) {
        for (int i = 0; i < cursos.size(); i++) {
            if (cursos.get(i).getId_curso().equals(curso.getId_curso())) {
                cursos.set(i, curso);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarPorId(String id_curso) {
        return cursos.removeIf(c -> c.getId_curso().equals(id_curso));
    }
}
