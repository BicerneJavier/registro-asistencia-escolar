package com.labsoftware.registro_asistencia_escolar.service;

import java.util.List;

import com.labsoftware.registro_asistencia_escolar.model.Curso;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoRequest;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoResponse;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponse;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponse;

public interface CursoService {
    CursoResponse guardar(CursoRequest request);
    List<CursoResponse> mostrarCursos();
    CursoResponse actualizar(Long id, CursoRequest request);
    void eliminar(Long id);
    CursoResponse agregarAlumno(Long cursoId, Long alumnoId);
    void quitarAlumno(Long cursoId, Long alumnoId);
    List<AlumnoResponse> obtenerAlumnos(Long cursoId);
    ProfesorResponse obtenerProfesor(Long cursoId);
    CursoResponse cambiarProfesor(Long cursoId, Long profesorId);
    CursoResponse buscarPorId(Long id);
    Curso buscarEntityPorId(Long id);
    CursoResponse buscarPorMateria(String materia);
    List<CursoResponse> buscarPorAula(String aula);
}
