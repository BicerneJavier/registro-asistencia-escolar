package com.labsoftware.registro_asistencia_escolar.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API - Registro de Asistencia Escolar",
        version = "1.0",
        description = """
        Sistema para la gestión de asistencias en una institución educativa.\n
        Alumno: Bicerne Javier\n
        Materia: Laboratorio de Software\n
        Universidad: UNPAZ
        """
    )
)
public class OpenApiConfig {
}