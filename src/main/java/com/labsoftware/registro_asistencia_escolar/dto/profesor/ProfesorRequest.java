package com.labsoftware.registro_asistencia_escolar.dto.profesor;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorRequest {
    @Schema(description = "Nombre del profesor",example = "Ignacio")
    @NotBlank(message = "El nombre no puede estar vacio") 
    @Size(min = 3, max = 30, message = "El nombre debe tener entre 3 a 30 caracteres")
    private String nombre;
    
    @Schema(description = "Apellido del profesor", example = "Castillo")
    @NotBlank(message = "El apellido no puede estar vacio")
    @Size(min = 3, max = 30, message = "El apellido debe tener entre 3 a 30 caracteres")
    private String apellido;

    @Schema(description = "Email del profesor", example = "ignaciotest@gmail.com")
    @Email(message = "Formato de email inválido")
    @NotBlank(message = "El email no puede estar vacio")
    @Size(max = 50, message = "El email debe tener máximo 50 caracteres")
    private String email;

    @Schema(description = "Dni del profesor", example = "36232123")
    @NotBlank(message = "El dni no puede estar vacio")
    @Pattern(regexp = "\\d{7,8}", message = "El dni debe tener entre 7 a 8 dígitos")
    private String dni;

    @Schema(description = "Contraseña del profesor", example = "profe123")
    @NotBlank(message = "El password no puede estar vacio")
    @Size(min = 5, max = 100, message = "El password debe tener entre 5 y 100 caracteres")
    private String password;

    @Schema(description = "Especialidad del profesor", example = "Bases de datos")
    @NotBlank(message = "La especialidad no puede estar vacia")
    @Size(min = 3, max = 100, message = "La especialidad debe tener entre 3 y 100 caracteres" )
    private String especialidad;
}
