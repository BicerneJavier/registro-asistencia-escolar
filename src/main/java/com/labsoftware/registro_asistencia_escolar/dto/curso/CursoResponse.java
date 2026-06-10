package com.labsoftware.registro_asistencia_escolar.dto.curso;

import java.time.LocalTime;
import java.util.List;

import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponseSimple;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponseSimple;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CursoResponse {
    @Schema(description = "ID del curso", example = "1")
    private Long id;

    @Schema(description = "Nombre de la materia", example = "Programación orientada a objetos")
    private String materia;

    @Schema(description = "Hora de inicio de las clases", example = "18:00")
    private LocalTime horaInicio;

    @Schema(description = "Hora de finalización de las clases", example = "22:00")
    private LocalTime horaFin;

    @Schema(description = "Aula del curso", example = "140")
    private String aula;

    @Schema(description = "Información simple del profesor del curso")
    private ProfesorResponseSimple profesor;

    @Schema(description = "Lista de alumnos inscriptos en el curso")
    private List<AlumnoResponseSimple> alumnos;
}
