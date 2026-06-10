package com.labsoftware.registro_asistencia_escolar.mapper;

import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoRequest;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoResponse;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoResponseSimple;
import com.labsoftware.registro_asistencia_escolar.model.Curso;
import com.labsoftware.registro_asistencia_escolar.model.Profesor;

public class CursoMapper {
    public static Curso toEntity(CursoRequest dto, Profesor profesor){
        Curso curso = new Curso();
        curso.setMateria(dto.getMateria());
        curso.setHoraInicio(dto.getHoraInicio());
        curso.setHoraFin(dto.getHoraFin());
        curso.setAula(dto.getAula());
        curso.setProfesor(profesor);
        return curso;
    }
    public static CursoResponse toResponse(Curso curso){
        return new CursoResponse(
            curso.getId(), 
            curso.getMateria(),
            curso.getHoraInicio(),
            curso.getHoraFin(),
            curso.getAula(),
            ProfesorMapper.toResponseSimple(curso.getProfesor()),
            curso.getAlumnos()
                .stream()
                .map(AlumnoMapper::toResponseSimple)
                .toList());
    }
    public static CursoResponseSimple toResponseSimple(Curso curso){
        return new CursoResponseSimple(curso.getId(), curso.getMateria());
    }
}
