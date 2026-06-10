package com.labsoftware.registro_asistencia_escolar.service;

import java.util.List;

import com.labsoftware.registro_asistencia_escolar.model.Profesor;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorRequest;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponse;

public interface ProfesorService {
    ProfesorResponse guardar(ProfesorRequest request);
    List<ProfesorResponse> mostrarProfesores();
    ProfesorResponse actualizar(Long id, ProfesorRequest request);
    void eliminar(Long id);
    ProfesorResponse buscarPorId(Long id);
    Profesor buscarEntityPorId(Long id);
    List<ProfesorResponse> buscarPorNombre(String nombre);
    List<ProfesorResponse> buscarPorApellido(String apellido);
    ProfesorResponse buscarPorEmail(String email);
    ProfesorResponse buscarPorDni(String dni);
    ProfesorResponse buscarPorEspecialidad(String especialidad);
}
