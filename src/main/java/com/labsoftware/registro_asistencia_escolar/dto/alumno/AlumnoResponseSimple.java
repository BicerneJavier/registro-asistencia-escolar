package com.labsoftware.registro_asistencia_escolar.dto.alumno;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoResponseSimple {
    @Schema(description = "ID del alumno", example = "1")
    private Long id;

    @Schema(description = "Nombre del alumno", example = "Rodrigo")
    private String nombre;

    @Schema(description = "Apellido del alumno", example = "Díaz")
    private String apellido;
}
