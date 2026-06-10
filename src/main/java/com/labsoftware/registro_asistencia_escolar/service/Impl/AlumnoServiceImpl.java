package com.labsoftware.registro_asistencia_escolar.service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.labsoftware.registro_asistencia_escolar.model.Alumno;
import com.labsoftware.registro_asistencia_escolar.mapper.AlumnoMapper;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoRequest;
import com.labsoftware.registro_asistencia_escolar.dto.alumno.AlumnoResponse;
import com.labsoftware.registro_asistencia_escolar.service.AlumnoService;
import com.labsoftware.registro_asistencia_escolar.repository.AlumnoRepository;

@Service
public class AlumnoServiceImpl implements AlumnoService{

    //Inyección de dependencia por constructor
    private final AlumnoRepository alumnoRepository;

    public AlumnoServiceImpl(AlumnoRepository alumnoRepository){
        this.alumnoRepository = alumnoRepository;
    }

    @Override
    public AlumnoResponse guardar(AlumnoRequest request) {
        //Mapeamos el body a una entidad
        Alumno alumno = AlumnoMapper.toEntity(request); 

        //Guarda en la DB y en una variable el objeto (entidad)
        Alumno guardado = alumnoRepository.save(alumno); 

        //Retorna la entidad mapeada a dto como respuesta
        return AlumnoMapper.toResponse(guardado);
    }
    
    @Override
    public List<AlumnoResponse> mostrarAlumnos() {
        return alumnoRepository.findAll()
            .stream()
            .map(AlumnoMapper::toResponse)
            .toList();
    }

    //JPA detecta si el alumno existe (id) y hace INSERT o UPDATE según corresponda
    @Override
    public AlumnoResponse actualizar(Long id, AlumnoRequest request) {
        Alumno alumno = buscarEntityPorId(id);

        //Actualizamos los datos
        alumno.setNombre(request.getNombre());
        alumno.setApellido(request.getApellido());
        alumno.setEmail(request.getEmail());
        alumno.setDni(request.getDni());
        alumno.setPassword(request.getPassword());
        alumno.setLegajo(request.getLegajo());

        Alumno guardado = alumnoRepository.save(alumno);
        return AlumnoMapper.toResponse(guardado);
    }

    @Override
    public void eliminar(Long id) {
        Alumno alumno = buscarEntityPorId(id);
        alumnoRepository.delete(alumno);
    }

    //Devuelve DTO
    @Override
    public AlumnoResponse buscarPorId(Long id){
        return AlumnoMapper.toResponse(buscarEntityPorId(id));
    }

    //Devuelve Entidad (Base de datos)
    @Override
    public Alumno buscarEntityPorId(Long id){
        return alumnoRepository.findById(id).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
    }

    @Override
    public List<AlumnoResponse> buscarPorNombre(String nombre) {
        return alumnoRepository.findByNombre(nombre)
            .stream()
            .map(AlumnoMapper::toResponse)
            .toList();
    }

    @Override
    public List<AlumnoResponse> buscarPorApellido(String apellido) {
        return alumnoRepository.findByApellido(apellido)
            .stream()
            .map(AlumnoMapper::toResponse)
            .toList();
    }

    @Override
    public AlumnoResponse buscarPorEmail(String email) {
        Alumno alumno = alumnoRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        return AlumnoMapper.toResponse(alumno);
    }

    @Override
    public AlumnoResponse buscarPorDni(String dni) {
        Alumno alumno = alumnoRepository.findByDni(dni).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        return AlumnoMapper.toResponse(alumno);
    }

    @Override
    public AlumnoResponse buscarPorLegajo(Integer legajo) {
        Alumno alumno = alumnoRepository.findByLegajo(legajo).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        return AlumnoMapper.toResponse(alumno);
    }
}

