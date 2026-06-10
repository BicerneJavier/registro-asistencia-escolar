package com.labsoftware.registro_asistencia_escolar.dto.curso;

import java.time.LocalTime;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CursoRequest {
    @Schema(description = "Nombre de la materia", example = "Programación orientada a objetos")
    @NotBlank(message = "El nombre del curso no puede estar vacio")
    @Size(min = 3, max = 50, message = "El nombre del curso debe tener entre 3 y 50 caracteres")
    private String materia;

    @Schema(description = "Hora de inicio de las clases", example = "18:00")
    @NotNull(message = "La hora de inicio no puede ser nula")
    private LocalTime horaInicio;
    
    @Schema(description = "Hora de finalización de las clases", example = "22:00")
    @NotNull(message = "La hora final no puede ser nula")
    private LocalTime horaFin;

    @Schema(description = "Aula del curso", example = "140")
    @NotBlank(message = "El aula no puede estar vacio")
    @Size(min = 2, max = 20, message = "El aula debe tener entre 2 y 20 caracteres")
    private String aula;

    @Schema(description = "ID del profesor que dictará el curso", example = "7")
    @NotNull(message = "Se debe seleccionar un profesor válido")
    private Long profesorId;
}
