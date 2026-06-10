package com.labsoftware.registro_asistencia_escolar.service;

import java.util.List;

import com.labsoftware.registro_asistencia_escolar.model.Alumno;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoRequest;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponse;

public interface AlumnoService {
    AlumnoResponse guardar(AlumnoRequest request);
    List<AlumnoResponse> mostrarAlumnos();
    AlumnoResponse actualizar(Long id, AlumnoRequest request);
    void eliminar(Long id);
    AlumnoResponse buscarPorId(Long id);
    Alumno buscarEntityPorId(Long id);
    List<AlumnoResponse> buscarPorNombre(String nombre);
    List<AlumnoResponse> buscarPorApellido(String apellido);
    AlumnoResponse buscarPorEmail(String email);
    AlumnoResponse buscarPorDni(String dni);
    AlumnoResponse buscarPorLegajo(Integer legajo);
}
