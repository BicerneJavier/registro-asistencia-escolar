package com.labsoftware.registro_asistencia_escolar.dto.asistencia;

import java.time.LocalDate;

import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponseSimple;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoResponseSimple;
import com.labsoftware.registro_asistencia_escolar.model.EstadoAsistencia;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AsistenciaResponse {
    @Schema(description = "ID de la asistencia", example = "1")
    private Long id;

    @Schema(description = "Fecha de la asistencia", example = "2026-06-10")
    private LocalDate fecha; 

    @Schema(description = "Estado de la asistencia", example = "PRESENTE")
    private EstadoAsistencia estadoAsistencia;

    @Schema(description = "Información simple del alumno")
    private AlumnoResponseSimple alumno;

    @Schema(description = "Información simple del curso")
    private CursoResponseSimple curso;
}
