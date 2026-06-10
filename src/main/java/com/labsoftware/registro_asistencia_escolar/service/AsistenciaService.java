package com.labsoftware.registro_asistencia_escolar.service;

import java.time.LocalDate;
import java.util.List;

import com.labsoftware.registro_asistencia_escolar.model.Asistencia;
import com.labsoftware.registro_asistencia_escolar.model.EstadoAsistencia;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.AsistenciaRequest;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.AsistenciaResponse;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.EstadisticasAsistenciaResponse;


public interface AsistenciaService {
    AsistenciaResponse guardar(AsistenciaRequest asistencia);
    List<AsistenciaResponse> mostrarAsistencias();
    AsistenciaResponse actualizar(AsistenciaRequest asistencia, Long id);
    void eliminar(Long id);
    AsistenciaResponse buscarPorId(Long id);
    Asistencia buscarEntityPorId(Long id);
    List<AsistenciaResponse> buscarPorAlumno(Long alumnoId);
    List<AsistenciaResponse> buscarPorCurso(Long cursoId);
    List<AsistenciaResponse> buscarPorAlumnoYCurso(Long alumnoId, Long cursoId);
    List<AsistenciaResponse> buscarPorFecha(LocalDate fecha);
    List<AsistenciaResponse> buscarPorEstadoAsistencia(EstadoAsistencia estadoAsistencia);
    EstadisticasAsistenciaResponse obtenerEstadisticasAlumno(Long alumnoId);
}
