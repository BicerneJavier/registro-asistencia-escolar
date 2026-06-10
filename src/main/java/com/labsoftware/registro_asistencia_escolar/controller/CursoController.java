package com.labsoftware.registro_asistencia_escolar.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponse;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoRequest;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoResponse;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponse;
import com.labsoftware.registro_asistencia_escolar.service.CursoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/cursos")
@Tag(name = "Cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService){
        this.cursoService = cursoService;
    }

    @Operation(summary = "Crear un curso")
    @PostMapping
    public ResponseEntity<CursoResponse> guardar(@Valid @RequestBody CursoRequest request){
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(cursoService.guardar(request));
    }

    @Operation(summary = "Mostrar todos los cursos")
    @GetMapping
    public ResponseEntity<List<CursoResponse>> mostrarCursos(){
        return ResponseEntity.ok(cursoService.mostrarCursos());
    }

    @Operation(summary = "Actualizar un curso")
    @PutMapping("/{id}")
    public ResponseEntity<CursoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CursoRequest request){
        return ResponseEntity.ok(cursoService.actualizar(id, request));
    }

    @Operation(summary = "Eliminar un curso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        cursoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Buscar curso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(cursoService.buscarPorId(id));
    }

    @Operation(summary = "Agregar un alumno a un curso")
    @PostMapping("/{cursoId}/alumnos/{alumnoId}")
    public ResponseEntity<CursoResponse> agregarAlumno(@PathVariable Long cursoId, @PathVariable Long alumnoId){
        return ResponseEntity   
            .status(HttpStatus.CREATED)
            .body(cursoService.agregarAlumno(cursoId, alumnoId));
    }
    
    @Operation(summary = "Quitar un alumno de un curso")
    @DeleteMapping("/{cursoId}/alumnos/{alumnoId}")
    public ResponseEntity<Void> quitarAlumno(@PathVariable Long cursoId, @PathVariable Long alumnoId){
        cursoService.quitarAlumno(cursoId, alumnoId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Obtener todos los alumnos de un curso")
    @GetMapping("/{cursoId}/alumnos")
    public ResponseEntity<List<AlumnoResponse>> obtenerAlumnos(@PathVariable Long cursoId){
        return ResponseEntity.ok(cursoService.obtenerAlumnos(cursoId));
    }

    @Operation(summary = "Obtener el profesor de un curso")
    @GetMapping("/{cursoId}/profesor")
    public ResponseEntity<ProfesorResponse> obtenerProfesor(@PathVariable Long cursoId){
        return ResponseEntity.ok(cursoService.obtenerProfesor(cursoId));
    }

    @Operation(summary = "Cambiar el profesor de un curso")
    @PutMapping("/{cursoId}/profesor/{profesorId}")
    public ResponseEntity<CursoResponse> cambiarProfesor(@PathVariable Long cursoId,  @PathVariable Long profesorId){
        return ResponseEntity.ok(cursoService.cambiarProfesor(cursoId, profesorId));
    }

    @Operation(summary = "Buscar curso por el nombre")
    @GetMapping("/materia")
    public ResponseEntity<CursoResponse> buscarPorMateria(@RequestParam String materia){
        return ResponseEntity.ok(cursoService.buscarPorMateria(materia));
    }

    @Operation(summary = "Buscar cursos por el aula")
    @GetMapping("/aula")
    public ResponseEntity<List<CursoResponse>> buscarPorAula(@RequestParam String aula){
        return ResponseEntity.ok(cursoService.buscarPorAula(aula));
    }
}
