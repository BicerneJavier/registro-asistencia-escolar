package com.labsoftware.registro_asistencia_escolar.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labsoftware.registro_asistencia_escolar.model.Asistencia;
import com.labsoftware.registro_asistencia_escolar.model.EstadoAsistencia;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long>{
    //Verifica si existe una asistencia con ese alumno, curso y fecha
    boolean existsByFechaAndAlumnoIdAndCursoId(LocalDate fecha,Long alumnoId,Long cursoId);
    //Verifica si existe una asistencia con ese alumno, curso y fecha pero excluyendo la asistencia con ese id
    boolean existsByFechaAndAlumnoIdAndCursoIdAndIdNot(LocalDate fecha, Long alumnoId, Long cursoId, Long id);
    List<Asistencia> findByAlumnoId(Long alumnoId);
    List<Asistencia> findByCursoId(Long cursoId);
    List<Asistencia> findByAlumnoIdAndCursoId(Long alumnoId, Long cursoId);
    List<Asistencia> findByFecha(LocalDate fecha);
    List<Asistencia> findByEstadoAsistencia(EstadoAsistencia estadoAsistencia);
}
