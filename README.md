# Sistema de Resgistro de Asistencias

API REST desarrollada con Spring Boot para la gestión de alumnos, profesores, cursos y asistencias. El proyecto fue diseñado aplicando una arquitectura en capas basada en el patrón MVC, utilizando buenas prácticas de desarrollo backend, persistencia con JPA y documentación automática mediante Swagger.

## Objetivos del Proyecto

El sistema permite:

- Gestionar alumnos y profesores.
- Administrar cursos.
- Registrar asistencias.
- Validar reglas de negocio y restricciones del sistema.
- Exponer una API REST documentada para su consumo y prueba.

## Arquitectura

La aplicación sigue una arquitectura en capas basada en el patrón MVC:

### Model

Representa las entidades del dominio y sus relaciones.

Entidades principales:

- Usuario
- Alumno
- Profesor
- Curso
- Asistencia

### Controller

Recibe las solicitudes HTTP, valida la información de entrada y devuelve las respuestas correspondientes.

### Service

Contiene la lógica de negocio y las reglas del sistema.

Ejemplos:

- Evitar registros duplicados.
- Gestionar inscripciones.
- Registrar asistencias.

### Repository

Responsable del acceso a la base de datos mediante Spring Data JPA.

Permite realizar:

- Consultas
- Altas
- Modificaciones
- Eliminaciones

### DTO (Data Transfer Object)

Se utilizan para intercambiar información entre cliente y servidor sin exponer directamente las entidades.

- Request DTO → datos recibidos.
- Response DTO → datos enviados.

### Mapper

Convierte entidades en DTOs y DTOs en entidades, manteniendo separadas las responsabilidades de cada capa.

## Modelo de Datos

### Relaciones principales

- Alumno y Profesor heredan de Usuario.
- Un Profesor puede dictar varios Cursos.
- Un Alumno puede inscribirse en varios Cursos.
- Un Curso puede contener varios Alumnos.
- La relación Alumno-Curso se implementa mediante una tabla intermedia.
- Asistencia registra la participación de un Alumno en un Curso en una fecha determinada.

### Decisiones de Diseño

- Se creó una entidad base Usuario para centralizar información común y evitar duplicación de código.
- Alumno y Profesor comparten el mismo identificador heredado.
- Se utilizó una relación muchos a muchos entre Alumno y Curso.
- El modelo queda preparado para una futura integración con autenticación y autorización.

## Tecnologías Utilizadas

| Tecnología         | Uso                            |
| ------------------ | ------------------------------ |
| Java 21            | Lenguaje de programación       |
| Spring Boot        | Framework principal            |
| Spring Web MVC     | API REST                       |
| Spring Data JPA    | Persistencia                   |
| Hibernate          | Implementación JPA             |
| PostgreSQL         | Base de datos                  |
| Jakarta Validation | Validaciones                   |
| Swagger / OpenAPI  | Documentación de la API        |
| Lombok             | Reducción de código repetitivo |
| Maven              | Gestión de dependencias        |
| Git y GitHub       | Control de versiones           |

## Conceptos Aplicados

### Programación Orientada a Objetos

**Encapsulamiento**

- Uso de atributos privados con getters y setters generados por Lombok.

**Herencia**

- Alumno y Profesor heredan de Usuario.

**Responsabilidad Única (SRP)**

- Cada capa cumple una función específica.

**Inversión de Dependencias (DIP)**

- Spring administra e inyecta las dependencias mediante constructor.

**Abstracción**

- Uso de Spring Data JPA mediante interfaces y repositorios.

## Flujo de una Petición

1. El cliente envía una solicitud HTTP.
2. El Controller recibe la petición.
3. El DTO Request transporta los datos recibidos.
4. El Mapper convierte el DTO en una entidad.
5. El Service ejecuta la lógica de negocio.
6. El Repository realiza las operaciones sobre la base de datos.
7. PostgreSQL almacena o recupera la información.
8. Los datos regresan al Repository.
9. El Service procesa el resultado.
10. El Mapper convierte la entidad en DTO Response.
11. El Controller devuelve la respuesta al cliente.

## Dificultades Encontradas

### Diferenciación entre Alumno y Profesor

Inicialmente ambas entidades eran muy similares. La solución fue implementar una entidad base Usuario con herencia y roles.

### Modelado de Relaciones

Fue necesario analizar cuidadosamente las reglas del negocio para definir correctamente las asociaciones entre las entidades.

### Exposición de Datos

Se implementaron DTOs y Mappers para evitar exponer directamente las entidades y mantener desacoplada la API.

## Reflexión Final

Este proyecto me permitió comprender mejor cómo funciona una aplicación backend desarrollada con Spring Boot. Aprendí a trabajar con una arquitectura en capas utilizando MVC, DTOs y Mappers para organizar el código y separar responsabilidades.

También mejoré mis conocimientos sobre modelado de entidades y relaciones, documentación de APIs con Swagger y persistencia de datos mediante Spring Data JPA.

Sin embargo, el aprendizaje más importante fue entender el flujo completo de una aplicación real: cómo una solicitud atraviesa las distintas capas del sistema hasta obtener la información de la base de datos y devolver una respuesta al usuario. Esta experiencia me ayudó a comprender mejor la estructura y organización de los proyectos backend profesionales.
