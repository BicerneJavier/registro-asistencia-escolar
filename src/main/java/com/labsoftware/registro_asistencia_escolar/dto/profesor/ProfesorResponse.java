package com.labsoftware.registro_asistencia_escolar.dto.profesor;

import com.labsoftware.registro_asistencia_escolar.model.Role;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorResponse {
    @Schema(description = "ID del profesor", example = "7")
    private Long id;

    @Schema(description = "Nombre del profesor", example = "Ignacio")
    private String nombre;

    @Schema(description = "Apellido del profesor", example = "Castillo")
    private String apellido;

    @Schema(description = "Email del profesor", example = "ignaciotest@gmail.com")
    private String email;

    @Schema(description = "Dni del profesor", example = "36232123")
    private String dni;

    @Schema(description = "Rol del profesor", example = "PROFESOR")
    private Role role;

    @Schema(description = "Especialidad del profesor", example = "Bases de datos")
    private String especialidad;
}
