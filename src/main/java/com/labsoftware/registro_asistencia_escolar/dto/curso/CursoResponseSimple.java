package com.labsoftware.registro_asistencia_escolar.dto.curso;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CursoResponseSimple {
    @Schema(description = "ID del curso" , example = "1")
    private Long id;

    @Schema(description = "Nombre de la materia", example = "Programación orientada a objetos")
    private String materia;
}
