package com.labsoftware.registro_asistencia_escolar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labsoftware.registro_asistencia_escolar.model.Alumno;

public interface AlumnoRepository extends JpaRepository<Alumno, Long>  {
    //Consultas Personalizadas (Métodos derivados)
    List<Alumno> findByNombre(String nombre);
    List<Alumno> findByApellido(String apellido);
    Optional<Alumno> findByEmail(String email);
    Optional<Alumno> findByDni(String dni);
    Optional<Alumno> findByLegajo(Integer legajo);
}
