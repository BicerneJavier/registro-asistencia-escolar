package com.labsoftware.registro_asistencia_escolar.mapper;

import com.labsoftware.registro_asistencia_escolar.model.Profesor;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorRequest;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponse;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponseSimple;
import com.labsoftware.registro_asistencia_escolar.model.Role;

public class ProfesorMapper {
    public static Profesor toEntity(ProfesorRequest dto){
        Profesor profesor = new Profesor();
        profesor.setNombre(dto.getNombre());
        profesor.setApellido(dto.getApellido());
        profesor.setEmail(dto.getEmail());
        profesor.setDni(dto.getDni());
        profesor.setPassword(dto.getPassword());
        profesor.setRole(Role.PROFESOR);
        profesor.setEspecialidad(dto.getEspecialidad());
        return profesor;
    }
    public static ProfesorResponse toResponse(Profesor profesor){
        return new ProfesorResponse(
            profesor.getId(), 
            profesor.getNombre(),
            profesor.getApellido(),
            profesor.getEmail(),
            profesor.getDni(),
            profesor.getRole(),
            profesor.getEspecialidad());
    }
    public static ProfesorResponseSimple toResponseSimple(Profesor profesor){
        return new ProfesorResponseSimple(profesor.getId(), profesor.getNombre(),profesor.getApellido());
    }
}
