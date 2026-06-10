package com.labsoftware.registro_asistencia_escolar.dto.asistencia;

import java.time.LocalDate;

import com.labsoftware.registro_asistencia_escolar.model.EstadoAsistencia;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AsistenciaRequest {
    @Schema(description = "Fecha de la asistencia", example = "2026-06-10")
    @NotNull(message = "La fecha no puede ser nula")
    private LocalDate fecha;

    @Schema(description = "El ID del alumno", example = "3")
    @NotNull(message = "El alumno es obligatorio")
    private Long alumnoId;

    @Schema(description = "El ID del curso", example = "1")
    @NotNull(message = "El curso es obligatorio")
    private Long cursoId;

    @Schema(description = "Estado de la asistencia", example = "PRESENTE")
    @NotNull(message = "El estado de asistencia es obligatorio")
    private EstadoAsistencia estadoAsistencia;
}
