package com.labsoftware.registro_asistencia_escolar.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoRequest;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponse;
import com.labsoftware.registro_asistencia_escolar.service.AlumnoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/alumnos")
@Tag(name = "Alumnos")
public class AlumnoController {

    private final AlumnoService alumnoService;
    
    public AlumnoController(AlumnoService alumnoService){
        this.alumnoService = alumnoService;
    }

    @Operation(summary = "Crear un alumno")
    @PostMapping
    public ResponseEntity<AlumnoResponse> guardar(@Valid @RequestBody AlumnoRequest request){
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(alumnoService.guardar(request));
    }

    @Operation(summary = "Mostrar todos los alumnos")
    @GetMapping
    public ResponseEntity<List<AlumnoResponse>> mostrarAlumnos(){
        return ResponseEntity.ok(alumnoService.mostrarAlumnos());
    }

    @Operation(summary = "Actualizar un alumno")
    @PutMapping("/{id}")
    public ResponseEntity<AlumnoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody AlumnoRequest request){
        return ResponseEntity.ok(alumnoService.actualizar(id, request));
    }

    @Operation(summary = "Eliminar un alumno")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        alumnoService.eliminar(id);
        return ResponseEntity.noContent().build(); //No devuelvo nada, solo el codigo 204 (no content)
    }

    @Operation(summary = "Buscar alumno por ID")
    @GetMapping("/{id}")
    public ResponseEntity<AlumnoResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(alumnoService.buscarPorId(id));
    }

    @Operation(summary = "Buscar alumnos por nombre")
    @GetMapping("/nombre")
    public ResponseEntity<List<AlumnoResponse>> buscarPorNombre(@RequestParam String nombre){
        return ResponseEntity.ok(alumnoService.buscarPorNombre(nombre));
    }

    @Operation(summary = "Buscar alumnos por apellido")
    @GetMapping("/apellido")
    public ResponseEntity<List<AlumnoResponse>> buscarPorApellido(@RequestParam String apellido){
        return ResponseEntity.ok(alumnoService.buscarPorApellido(apellido));
    }

    @Operation(summary = "Buscar alumno por email")
    @GetMapping("/email")
    public ResponseEntity<AlumnoResponse> buscarPorEmail(@RequestParam String email){
        return ResponseEntity.ok(alumnoService.buscarPorEmail(email));
    }

    @Operation(summary = "Buscar alumno por DNI")
    @GetMapping("/dni")
    public ResponseEntity<AlumnoResponse> buscarPorDni(@RequestParam String dni){
        return ResponseEntity.ok(alumnoService.buscarPorDni(dni));
    }

    @Operation(summary = "Buscar alumno por legajo")
    @GetMapping("/legajo/{legajo}")
    public ResponseEntity<AlumnoResponse> buscarPorLegajo(@PathVariable Integer legajo){
        return ResponseEntity.ok(alumnoService.buscarPorLegajo(legajo));
    }
}
