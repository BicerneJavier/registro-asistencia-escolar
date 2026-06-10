package com.labsoftware.registro_asistencia_escolar.mapper;

import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoRequest;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponse;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponseSimple;
import com.labsoftware.registro_asistencia_escolar.model.Alumno;
import com.labsoftware.registro_asistencia_escolar.model.Role;

public class AlumnoMapper {

    // AlumnoRequest (body) -> Alumno (Entity)
    public static Alumno toEntity(AlumnoRequest dto) {
        Alumno alumno = new Alumno();
        alumno.setNombre(dto.getNombre());
        alumno.setApellido(dto.getApellido());
        alumno.setEmail(dto.getEmail());
        alumno.setDni(dto.getDni());
        alumno.setPassword(dto.getPassword());
        alumno.setRole(Role.ALUMNO);
        alumno.setLegajo(dto.getLegajo());
        return alumno;
    }

    // Alumno (Entity) -> AlumnoResponse(JSON)
    public static AlumnoResponse toResponse(Alumno alumno) {
        return new AlumnoResponse(
            alumno.getId(),
            alumno.getNombre(),
            alumno.getApellido(),
            alumno.getEmail(),
            alumno.getDni(),
            alumno.getRole(),
            alumno.getLegajo()
        );
    }

    //Versión más corta de AlumnoResponse
    public static AlumnoResponseSimple toResponseSimple(Alumno alumno){
        return new AlumnoResponseSimple(alumno.getId(), alumno.getNombre(),alumno.getApellido());
    }
}