package com.labsoftware.registro_asistencia_escolar.dto.profesor;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorResponseSimple {
    @Schema(description = "ID del profesor", example = "7")
    private Long id;

    @Schema(description = "Nombre del profesor", example = "Ignacio")
    private String nombre;
    
    @Schema(description = "Apellido del profesor", example = "Castillo")
    private String apellido;
}
