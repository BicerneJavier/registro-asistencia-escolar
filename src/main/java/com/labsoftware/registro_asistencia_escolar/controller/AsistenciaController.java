package com.labsoftware.registro_asistencia_escolar.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.labsoftware.registro_asistencia_escolar.dto.asistencia.AsistenciaRequest;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.AsistenciaResponse;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.EstadisticasAsistenciaResponse;
import com.labsoftware.registro_asistencia_escolar.model.EstadoAsistencia;
import com.labsoftware.registro_asistencia_escolar.service.AsistenciaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/asistencias")
@Tag(name = "Asistencias")
public class AsistenciaController {

    private final AsistenciaService asistenciaService;
    
    public AsistenciaController(AsistenciaService asistenciaService){
        this.asistenciaService = asistenciaService;
    }

    @Operation(summary = "Registrar una asistencia")
    @PostMapping
    public ResponseEntity<AsistenciaResponse> guardar(@Valid @RequestBody AsistenciaRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(asistenciaService.guardar(request));
    }

    @Operation(summary = "Mostrar todas las asistencias")
    @GetMapping
    public ResponseEntity<List<AsistenciaResponse>> mostrarAsistencias(){
        return ResponseEntity.ok(asistenciaService.mostrarAsistencias());
    }

    @Operation(summary = "Actualizar una asistencia")
    @PutMapping("/{id}")
    public ResponseEntity<AsistenciaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody AsistenciaRequest request){
        return ResponseEntity.ok(asistenciaService.actualizar(request, id));
    }

    @Operation(summary = "Eliminar una asistencia")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        asistenciaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Buscar asistencia por ID")
    @GetMapping("/{id}")
    public ResponseEntity<AsistenciaResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(asistenciaService.buscarPorId(id));
    }

    @Operation(summary = "Buscar asistencias por alumno")
    @GetMapping("/alumno/{id}")
    public ResponseEntity<List<AsistenciaResponse>> buscarPorAlumno(@PathVariable Long id){
        return ResponseEntity.ok(asistenciaService.buscarPorAlumno(id));
    }

    @Operation(summary = "Buscar asistencias por curso")
    @GetMapping("/curso/{id}")
    public ResponseEntity<List<AsistenciaResponse>> buscarPorCurso(@PathVariable Long id){
        return ResponseEntity.ok(asistenciaService.buscarPorCurso(id));
    }

    @Operation(summary = "Buscar asistencias por alumno y curso")
    @GetMapping("/alumno/{alumnoId}/curso/{cursoId}")
    public ResponseEntity<List<AsistenciaResponse>> buscarPorAlumnoYCurso(@PathVariable Long alumnoId, @PathVariable Long cursoId){
        return ResponseEntity.ok(asistenciaService.buscarPorAlumnoYCurso(alumnoId, cursoId));
    }
    
    @Operation(summary = "Buscar asistencias por fecha")
    @GetMapping("/fecha")
    public ResponseEntity<List<AsistenciaResponse>> buscarPorFecha(@RequestParam LocalDate fecha){
        return ResponseEntity.ok(asistenciaService.buscarPorFecha(fecha));
    }

    @Operation(summary = "Buscar asistencias por estado")
    @GetMapping("/estado")
    public ResponseEntity<List<AsistenciaResponse>> buscarPorEstadoAsistencia(@RequestParam EstadoAsistencia estado){
        return ResponseEntity.ok(asistenciaService.buscarPorEstadoAsistencia(estado));
    }

    @Operation(summary = "Obtener estadisticas de asistencia de un alumno")
    @GetMapping("/alumno/{id}/estadisticas")
    public ResponseEntity<EstadisticasAsistenciaResponse> obtenerEstadisticasAlumno(@PathVariable Long id){
        return ResponseEntity.ok(asistenciaService.obtenerEstadisticasAlumno(id));
    }
}
