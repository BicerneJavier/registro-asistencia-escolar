package com.labsoftware.registro_asistencia_escolar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labsoftware.registro_asistencia_escolar.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    // Verifica si ya existe un curso con ese nombre
    boolean existsByMateria(String materia);
    // Verifica si existe un curso con ese nombre ignorando el curso con el id que le pasemos
    boolean existsByMateriaAndIdNot(String materia, Long id);   
    Curso findByMateria(String materia);
    List<Curso> findByAula(String aula);
}
