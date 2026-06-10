package com.labsoftware.registro_asistencia_escolar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labsoftware.registro_asistencia_escolar.model.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    List<Profesor> findByNombre(String nombre);
    List<Profesor> findByApellido(String apellido);
    Optional<Profesor> findByEmail(String email);
    Optional<Profesor> findByDni(String dni);
    Optional<Profesor> findByEspecialidad(String especialidad);
}
