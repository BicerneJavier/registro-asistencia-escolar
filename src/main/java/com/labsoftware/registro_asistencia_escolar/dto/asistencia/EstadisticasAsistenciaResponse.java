package com.labsoftware.registro_asistencia_escolar.dto.asistencia;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstadisticasAsistenciaResponse {
    @Schema(description = "ID del alumno", example = "1")
    private Long alumnoId;

    @Schema(description = "Total de clases", example = "16")
    private long totalAsistencias;

    @Schema(description = "Cantidad de presentes", example = "12")
    private long presentes;

    @Schema(description = "Cantidad de ausentes", example = "4")
    private long ausentes;

    @Schema(description = "Cantidad de justificaciones", example = "0")
    private long justificados;

    @Schema(description = "Porcentaje de asistencia del alumno", example = "75.0")
    private double porcentajeAsistencia;

    @Schema(description = "Estado del alumno basado en el porcentaje de asistencia", example = "Regular")
    private String estado;
}
