package com.labsoftware.registro_asistencia_escolar.service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.labsoftware.registro_asistencia_escolar.model.Profesor;
import com.labsoftware.registro_asistencia_escolar.mapper.ProfesorMapper;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorRequest;
import com.labsoftware.registro_asistencia_escolar.dto.profesor.ProfesorResponse;
import com.labsoftware.registro_asistencia_escolar.service.ProfesorService;
import com.labsoftware.registro_asistencia_escolar.repository.ProfesorRepository;


@Service
public class ProfesorServiceImpl implements ProfesorService{

    private final ProfesorRepository profesorRepository;
    
    public ProfesorServiceImpl(ProfesorRepository profesorRepository){
        this.profesorRepository = profesorRepository;
    }

    @Override
    public ProfesorResponse guardar(ProfesorRequest request) {
        Profesor profesor = ProfesorMapper.toEntity(request);
        Profesor guardado = profesorRepository.save(profesor);
        return ProfesorMapper.toResponse(guardado);
    }

    @Override
    public List<ProfesorResponse> mostrarProfesores() {
        return profesorRepository.findAll()
            .stream()
            .map(ProfesorMapper::toResponse)
            .toList();
    }

    @Override
    public ProfesorResponse actualizar(Long id, ProfesorRequest request) {
        Profesor profesor = buscarEntityPorId(id);
        profesor.setNombre(request.getNombre());
        profesor.setApellido(request.getApellido());
        profesor.setEmail(request.getEmail());
        profesor.setDni(request.getDni());
        profesor.setPassword(request.getPassword());
        profesor.setEspecialidad(request.getEspecialidad());
        Profesor guardado = profesorRepository.save(profesor);
        return ProfesorMapper.toResponse(guardado);
    }

    @Override
    public void eliminar(Long id) {
        Profesor profesor = buscarEntityPorId(id);
        profesorRepository.delete(profesor);
    } 

    @Override
    public ProfesorResponse buscarPorId(Long id) {
        return ProfesorMapper.toResponse(buscarEntityPorId(id));
    }   
    
    @Override
    public Profesor buscarEntityPorId(Long id){
        return profesorRepository.findById(id).orElseThrow(()-> new RuntimeException("El profesor no fue encontrado"));
    }

    @Override
    public List<ProfesorResponse> buscarPorNombre(String nombre) {
        return profesorRepository.findByNombre(nombre)
            .stream()
            .map(ProfesorMapper::toResponse)
            .toList();
    }

    @Override
    public List<ProfesorResponse> buscarPorApellido(String apellido) {
        return profesorRepository.findByApellido(apellido)
            .stream()
            .map(ProfesorMapper::toResponse)
            .toList();
    }

    @Override
    public ProfesorResponse buscarPorEmail(String email) {
        Profesor profesor = profesorRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        return ProfesorMapper.toResponse(profesor);
    }

    @Override
    public ProfesorResponse buscarPorDni(String dni) {
        Profesor profesor = profesorRepository.findByDni(dni).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        return ProfesorMapper.toResponse(profesor);
    }

    @Override
    public ProfesorResponse buscarPorEspecialidad(String especialidad) {
        Profesor profesor = profesorRepository.findByEspecialidad(especialidad).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        return ProfesorMapper.toResponse(profesor);
    }
}
