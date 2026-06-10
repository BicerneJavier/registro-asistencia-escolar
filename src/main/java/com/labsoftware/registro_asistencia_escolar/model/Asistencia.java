package com.labsoftware.registro_asistencia_escolar.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "asistencia",
    uniqueConstraints = {@UniqueConstraint(columnNames = {"fecha", "alumno_id", "curso_id"})} //No se permiten asistencias duplicadas
    // Restricción de unicidad: fecha + alumno + curso (Clave candidata)
)
@Getter
@Setter
@NoArgsConstructor
public class Asistencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    // Muchas asistencias pueden estar asociadas a un alumno
    @ManyToOne(optional = false)
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    // Muchas asistencias pueden estar asociadas a un curso
    @ManyToOne(optional = false)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoAsistencia estadoAsistencia;

    public Asistencia(LocalDate fecha, Alumno alumno, Curso curso, EstadoAsistencia estadoAsistencia){
        this.fecha = fecha;
        this.alumno = alumno;
        this.curso = curso;
        this.estadoAsistencia = estadoAsistencia;
    }
}
