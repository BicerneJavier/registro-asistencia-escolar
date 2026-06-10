package com.labsoftware.registro_asistencia_escolar.dto.alumno;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoRequest {
    @Schema(description = "Nombre del alumno", example = "Rodrigo")
    @NotBlank(message = "El nombre no puede estar vacio") 
    @Size(min = 3, max = 30, message = "El nombre debe tener entre 3 a 30 caracteres")
    private String nombre;

    @Schema(description = "Apellido del alumno", example = "Díaz")
    @NotBlank(message = "El apellido no puede estar vacio")
    @Size(min = 3, max = 30, message = "El apellido debe tener entre 3 a 30 caracteres")
    private String apellido;

    @Schema(description = "Email del alumno", example = "rodrias@gmail.com")
    @Email(message = "Formato de email inválido")
    @NotBlank(message = "El email no puede estar vacio")
    @Size(max = 50, message = "El email debe tener máximo 50 caracteres")
    private String email;

    @Schema(description = "Dni del alumno", example = "41234567")
    @NotBlank(message = "El dni no puede estar vacio")
    @Pattern(regexp = "\\d{7,8}", message = "El dni debe tener entre 7 a 8 dígitos")
    private String dni;

    @Schema(description = "Contraseña del alumno", example = "12345")
    @NotBlank(message = "El password no puede estar vacio")
    @Size(min = 5, max = 100, message = "El password debe tener entre 5 y 100 caracteres")
    private String password;

    @Schema(description = "Número de legajo del alumno", example = "1234")
    @NotNull(message = "El legajo no puede estar vacio")
    @Min(value = 1, message = "El legajo debe ser mayor a 0")
    @Max(value = 9999, message = "El legajo debe tener máximo 4 dígitos")
    private Integer legajo;
}
