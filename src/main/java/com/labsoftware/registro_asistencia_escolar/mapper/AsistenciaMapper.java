package com.labsoftware.registro_asistencia_escolar.mapper;

import com.labsoftware.registro_asistencia_escolar.dto.asistencia.AsistenciaRequest;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.AsistenciaResponse;
import com.labsoftware.registro_asistencia_escolar.model.Alumno;
import com.labsoftware.registro_asistencia_escolar.model.Asistencia;
import com.labsoftware.registro_asistencia_escolar.model.Curso;

public class AsistenciaMapper {
    public static Asistencia toEntity(AsistenciaRequest dto, Alumno alumno, Curso curso){
        Asistencia asistencia = new Asistencia();
        asistencia.setFecha(dto.getFecha());
        asistencia.setAlumno(alumno);
        asistencia.setCurso(curso);
        asistencia.setEstadoAsistencia(dto.getEstadoAsistencia());
        return asistencia;
    }
    public static AsistenciaResponse toResponse(Asistencia asistencia){
        return new AsistenciaResponse(
            asistencia.getId(),
            asistencia.getFecha(),
            asistencia.getEstadoAsistencia(),
            AlumnoMapper.toResponseSimple(asistencia.getAlumno()),
            CursoMapper.toResponseSimple(asistencia.getCurso()));
    }
}
