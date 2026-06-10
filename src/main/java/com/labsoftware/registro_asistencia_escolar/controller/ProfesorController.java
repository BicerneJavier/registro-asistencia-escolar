package com.labsoftware.registro_asistencia_escolar.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.labsoftware.registro_asistencia_escolar.service.ProfesorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorRequest;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponse;

@RestController
@RequestMapping("/api/profesores")
@Tag(name = "Profesores")
public class ProfesorController {

    private final ProfesorService profesorService;
    
    public ProfesorController(ProfesorService profesorService){
        this.profesorService = profesorService;
    }

    @Operation(summary = "Crear un profesor")
    @PostMapping
    public ResponseEntity<ProfesorResponse> guardar(@Valid @RequestBody ProfesorRequest request){
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(profesorService.guardar(request));
    }

    @Operation(summary = "Mostrar todos los profesores")
    @GetMapping
    public ResponseEntity<List<ProfesorResponse>> mostrarProfesores(){
        return ResponseEntity.ok(profesorService.mostrarProfesores());
    }

    @Operation(summary = "Actualizar un profesor")
    @PutMapping("/{id}")
    public ResponseEntity<ProfesorResponse> actualizar(@PathVariable Long id, @Valid @RequestBody ProfesorRequest request){
        return ResponseEntity.ok(profesorService.actualizar(id, request));
    }

    @Operation(summary = "Eliminar un profesor")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        profesorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Buscar profesor por ID")
    @GetMapping("/{id}")
    public ResponseEntity<ProfesorResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(profesorService.buscarPorId(id));
    }

    @Operation(summary = "Buscar profesor por nombre")
    @GetMapping("/nombre")
    public ResponseEntity<List<ProfesorResponse>> buscarPorNombre(@RequestParam String nombre){
        return ResponseEntity.ok(profesorService.buscarPorNombre(nombre));
    }

    @Operation(summary = "Buscar profesor por apellido")
    @GetMapping("/apellido")
    public ResponseEntity<List<ProfesorResponse>> buscarPorApellido(@RequestParam String apellido){
        return ResponseEntity.ok(profesorService.buscarPorApellido(apellido));
    }

    @Operation(summary = "Buscar profesor por email")
    @GetMapping("/email")
    public ResponseEntity<ProfesorResponse> buscarPorEmail(@RequestParam String email){
        return ResponseEntity.ok(profesorService.buscarPorEmail(email));
    }

    @Operation(summary = "Buscar profesor por DNI")
    @GetMapping("/dni")
    public ResponseEntity<ProfesorResponse> buscarPorDni(@RequestParam String dni){
        return ResponseEntity.ok(profesorService.buscarPorDni(dni));
    }

    @Operation(summary = "Buscar profesor por especialidad")
    @GetMapping("/especialidad")
    public ResponseEntity<ProfesorResponse> buscarPorEspecialidad(@RequestParam String especialidad){
        return ResponseEntity.ok(profesorService.buscarPorEspecialidad(especialidad));
    }
}
