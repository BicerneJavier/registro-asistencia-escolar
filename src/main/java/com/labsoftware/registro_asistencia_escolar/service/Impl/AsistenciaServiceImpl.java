package com.labsoftware.registro_asistencia_escolar.service.Impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.labsoftware.registro_asistencia_escolar.model.Alumno;
import com.labsoftware.registro_asistencia_escolar.model.Curso;
import com.labsoftware.registro_asistencia_escolar.model.EstadoAsistencia;
import com.labsoftware.registro_asistencia_escolar.model.Asistencia;
import com.labsoftware.registro_asistencia_escolar.mapper.AsistenciaMapper;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.AsistenciaRequest;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.AsistenciaResponse;
import com.labsoftware.registro_asistencia_escolar.dto.asistencia.EstadisticasAsistenciaResponse;
import com.labsoftware.registro_asistencia_escolar.service.AsistenciaService;
import com.labsoftware.registro_asistencia_escolar.repository.AsistenciaRepository;
import com.labsoftware.registro_asistencia_escolar.service.AlumnoService;
import com.labsoftware.registro_asistencia_escolar.service.CursoService;

@Service
public class AsistenciaServiceImpl implements AsistenciaService{

    private final AsistenciaRepository asistenciaRepository;
    private final CursoService cursoService;
    private final AlumnoService alumnoService;

    public AsistenciaServiceImpl(AsistenciaRepository asistenciaRepository, CursoService cursoService, AlumnoService alumnoService){
        this.asistenciaRepository = asistenciaRepository;
        this.cursoService = cursoService;
        this.alumnoService = alumnoService;
    }

    @Override
    public AsistenciaResponse guardar(AsistenciaRequest request){
        if (asistenciaRepository.existsByFechaAndAlumnoIdAndCursoId(request.getFecha(), request.getAlumnoId(), request.getCursoId())){
            throw new IllegalArgumentException("Ya existe una asistencia para ese alumno, curso y fecha");
        }
        Curso curso = cursoService.buscarEntityPorId(request.getCursoId());
        Alumno alumno = alumnoService.buscarEntityPorId(request.getAlumnoId());
        Asistencia asistencia = AsistenciaMapper.toEntity(request, alumno, curso);
        Asistencia asistenciaRegistrada = asistenciaRepository.save(asistencia);
        return AsistenciaMapper.toResponse(asistenciaRegistrada);
    }

    @Override
    public List<AsistenciaResponse> mostrarAsistencias(){
        return asistenciaRepository.findAll()
            .stream()
            .map(AsistenciaMapper::toResponse)
            .toList();
    }

    @Override
    public AsistenciaResponse actualizar(AsistenciaRequest request, Long id){
        //Para evitar que actualicemos una asistencia con los mismos datos que otra ya existente
        if (asistenciaRepository.existsByFechaAndAlumnoIdAndCursoIdAndIdNot(
                request.getFecha(),
                request.getAlumnoId(),
                request.getCursoId(),
                id)) {
            throw new IllegalArgumentException("Ya existe otra asistencia con esa fecha, alumno y curso");
        }
        Asistencia asistencia = buscarEntityPorId(id);
        Curso curso = cursoService.buscarEntityPorId(request.getCursoId());
        Alumno alumno = alumnoService.buscarEntityPorId(request.getAlumnoId());
        asistencia.setFecha(request.getFecha());
        asistencia.setAlumno(alumno);
        asistencia.setCurso(curso);
        asistencia.setEstadoAsistencia(request.getEstadoAsistencia());
        Asistencia asistenciaRegistrada = asistenciaRepository.save(asistencia);
        return AsistenciaMapper.toResponse(asistenciaRegistrada);
    }

    @Override
    public void eliminar(Long id){
        Asistencia asistencia = buscarEntityPorId(id);
        asistenciaRepository.delete(asistencia);
    }

    @Override
    public AsistenciaResponse buscarPorId(Long id){
        return AsistenciaMapper.toResponse(buscarEntityPorId(id));
    }

    @Override
    public Asistencia buscarEntityPorId(Long id){
        return asistenciaRepository.findById(id).orElseThrow(() -> new RuntimeException("La asistencia no fue encontrada"));
    }

    @Override
    public List<AsistenciaResponse> buscarPorAlumno(Long alumnoId) {
        return asistenciaRepository.findByAlumnoId(alumnoId).
            stream()
            .map(AsistenciaMapper::toResponse)
            .toList();
    }

    @Override
    public List<AsistenciaResponse> buscarPorCurso(Long cursoId) {
        return asistenciaRepository.findByCursoId(cursoId).
            stream()
            .map(AsistenciaMapper::toResponse)
            .toList();
    }

    @Override
    public List<AsistenciaResponse> buscarPorAlumnoYCurso(Long alumnoId, Long cursoId) {
        return asistenciaRepository.findByAlumnoIdAndCursoId(alumnoId,cursoId).
            stream()
            .map(AsistenciaMapper::toResponse)
            .toList();
    }

    @Override
    public List<AsistenciaResponse> buscarPorFecha(LocalDate fecha) {
        return asistenciaRepository.findByFecha(fecha)
            .stream()
            .map(AsistenciaMapper::toResponse)
            .toList();
    }

    @Override
    public List<AsistenciaResponse> buscarPorEstadoAsistencia(EstadoAsistencia estadoAsistencia) {
        return asistenciaRepository.findByEstadoAsistencia(estadoAsistencia)
            .stream()
            .map(AsistenciaMapper::toResponse)
            .toList();
    }

    @Override
    public EstadisticasAsistenciaResponse obtenerEstadisticasAlumno(Long alumnoId) {
        alumnoService.buscarEntityPorId(alumnoId);

        //Lista de Asistencia por Alumno
        List<Asistencia> asistencias = asistenciaRepository.findByAlumnoId(alumnoId);
        
        //Filtro los presentes,ausentes y justificados de la lista y devuelvo la cantidad
        long presentes = asistencias
            .stream()
            .filter(a -> a.getEstadoAsistencia() == EstadoAsistencia.PRESENTE)
            .count();
        long ausentes = asistencias
            .stream()
            .filter(a -> a.getEstadoAsistencia() == EstadoAsistencia.AUSENTE)
            .count();
        long justificados = asistencias
            .stream()
            .filter(a -> a.getEstadoAsistencia() == EstadoAsistencia.JUSTIFICADO)
            .count();

        long totalAsistencias = asistencias.size();

        //Los justificados representan paros, feriados y cosas así que no cuentan como inasistencia
        long asistenciasValidas = totalAsistencias - justificados;

        //Evitar division por 0
        double porcentajeAsistencia = asistenciasValidas == 0
        ? 0
        : (double) presentes / asistenciasValidas * 100;

        String estado = porcentajeAsistencia >= 75 ? "Regular" : "Libre";
        return new EstadisticasAsistenciaResponse(alumnoId, totalAsistencias, presentes, ausentes, justificados, porcentajeAsistencia, estado);
    }
}
