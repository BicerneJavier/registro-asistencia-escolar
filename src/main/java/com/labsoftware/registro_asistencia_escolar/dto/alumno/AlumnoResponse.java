package com.labsoftware.registro_asistencia_escolar.dto.alumno;

import com.labsoftware.registro_asistencia_escolar.model.Role;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoResponse {
    @Schema(description = "ID del alumno", example = "1")
    private Long id;
    
    @Schema(description = "Nombre del alumno", example = "Rodrigo")
    private String nombre;

    @Schema(description = "Apellido del alumno", example = "Díaz")
    private String apellido;

    @Schema(description = "Email del alumno", example = "rodrias@gmail.com")
    private String email;

    @Schema(description = "Dni del alumno", example = "41234567")
    private String dni;

    @Schema(description = "Rol del alumno", example = "ALUMNO")
    private Role role;

    @Schema(description = "Número de legajo del alumno", example = "1234")
    private Integer legajo;
}
