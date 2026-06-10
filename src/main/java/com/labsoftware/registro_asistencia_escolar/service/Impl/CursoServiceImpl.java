package com.labsoftware.registro_asistencia_escolar.service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.labsoftware.registro_asistencia_escolar.model.Alumno;
import com.labsoftware.registro_asistencia_escolar.model.Profesor;
import com.labsoftware.registro_asistencia_escolar.model.Curso;
import com.labsoftware.registro_asistencia_escolar.service.AlumnoService;
import com.labsoftware.registro_asistencia_escolar.service.ProfesorService;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponse;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponse;
import com.labsoftware.registro_asistencia_escolar.mapper.AlumnoMapper;
import com.labsoftware.registro_asistencia_escolar.mapper.ProfesorMapper;
import com.labsoftware.registro_asistencia_escolar.mapper.CursoMapper;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoRequest;
import com.labsoftware.registro_asistencia_escolar.dto.curso.CursoResponse;
import com.labsoftware.registro_asistencia_escolar.service.CursoService;
import com.labsoftware.registro_asistencia_escolar.repository.CursoRepository;


@Service
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;    
    private final ProfesorService profesorService;
    private final AlumnoService alumnoService;

    public CursoServiceImpl(CursoRepository cursoRepository, ProfesorService profesorService, AlumnoService alumnoService){
        this.cursoRepository = cursoRepository;
        this.profesorService = profesorService;
        this.alumnoService = alumnoService;
    }

    //Validación de horario
    private void validarHorario(CursoRequest request) {
        if (!request.getHoraFin().isAfter(request.getHoraInicio())) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la hora de inicio");
        }
    }

    @Override
    public CursoResponse guardar(CursoRequest request) {
        validarHorario(request);
        if (cursoRepository.existsByMateria(request.getMateria())){
            throw new RuntimeException("Ya existe un curso con ese nombre");
        }
        Profesor profesor = profesorService.buscarEntityPorId(request.getProfesorId());
        Curso curso = CursoMapper.toEntity(request, profesor);
        Curso cursoGuardado = cursoRepository.save(curso);
        return CursoMapper.toResponse(cursoGuardado);
    }

    @Override
    public List<CursoResponse> mostrarCursos() {
        return cursoRepository.findAll()
            .stream()
            .map(CursoMapper::toResponse)
            .toList();
    }

    @Override
    public CursoResponse actualizar(Long id, CursoRequest request) {
        validarHorario(request);
        if (cursoRepository.existsByMateriaAndIdNot(request.getMateria(), id)){
            throw new RuntimeException("Ya existe un curso con ese nombre");
        }
        Curso curso = buscarEntityPorId(id);
        curso.setMateria(request.getMateria());
        curso.setHoraInicio(request.getHoraInicio());
        curso.setHoraFin(request.getHoraFin());
        curso.setAula(request.getAula());
        curso.setProfesor(profesorService.buscarEntityPorId(request.getProfesorId()));
        Curso cursoActualizado = cursoRepository.save(curso);
        return CursoMapper.toResponse(cursoActualizado);
    }

    @Override
    public void eliminar(Long id) {
        Curso curso = buscarEntityPorId(id);
        cursoRepository.delete(curso);
    }

    @Override
    public CursoResponse buscarPorId(Long id) {
        return CursoMapper.toResponse(buscarEntityPorId(id));
    }

    @Override
    public Curso buscarEntityPorId(Long id) {
        return cursoRepository.findById(id).orElseThrow(()-> new RuntimeException("El curso no fue encontrado"));
    }

    @Override
    public CursoResponse agregarAlumno(Long cursoId, Long alumnoId) {
        Alumno alumno = alumnoService.buscarEntityPorId(alumnoId);
        Curso curso = buscarEntityPorId(cursoId);
        curso.agregarAlumno(alumno);
        Curso cursoActualizado = cursoRepository.save(curso);
        return CursoMapper.toResponse(cursoActualizado);
    }

    @Override
    public void quitarAlumno(Long cursoId, Long alumnoId) {
        Alumno alumno = alumnoService.buscarEntityPorId(alumnoId);
        Curso curso = buscarEntityPorId(cursoId);
        curso.quitarAlumno(alumno);
        cursoRepository.save(curso);
    }

    @Override
    public List<AlumnoResponse> obtenerAlumnos(Long cursoId) {
        Curso curso = buscarEntityPorId(cursoId);
        return curso.getAlumnos()
            .stream()
            .map(AlumnoMapper::toResponse)
            .toList();
    }

    @Override
    public ProfesorResponse obtenerProfesor(Long cursoId) {
        Curso curso = buscarEntityPorId(cursoId);
        return ProfesorMapper.toResponse(curso.getProfesor());
    }

    @Override
    public CursoResponse cambiarProfesor(Long cursoId, Long profesorId) {
        Curso curso = buscarEntityPorId(cursoId);
        Profesor profesor = profesorService.buscarEntityPorId(profesorId);
        curso.setProfesor(profesor);
        Curso cursoActualizado = cursoRepository.save(curso);
        return CursoMapper.toResponse(cursoActualizado);
    }

    @Override
    public CursoResponse buscarPorMateria(String materia) {
        return CursoMapper.toResponse(cursoRepository.findByMateria(materia));
    }

    @Override
    public List<CursoResponse> buscarPorAula(String aula) {
        return cursoRepository.findByAula(aula)
            .stream()
            .map(CursoMapper::toResponse)
            .toList();
    }
}
