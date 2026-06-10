package com.labsoftware.registro_asistencia_escolar.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cursos")
@Getter
@Setter
@NoArgsConstructor
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //No se puede repetir una materia con el mismo nombre
    @Column(nullable = false, unique = true ,length = 50) 
    private String materia;

    @Column(nullable = false)
    private LocalTime horaInicio;

    @Column(nullable = false)
    private LocalTime horaFin;

    @Column(nullable = false, length = 20)
    private String aula;

    //Un curso tiene un profesor
    @ManyToOne(optional = false)
    @JoinColumn(name = "profesor_id", nullable = false)
    private Profesor profesor;

    //Tabla intermedia para la relación muchos a muchos entre Curso y Alumno
    @ManyToMany
    @JoinTable(
        name = "curso_alumno",
        joinColumns = @JoinColumn(name = "curso_id"),
        inverseJoinColumns = @JoinColumn(name = "alumno_id")
    )
    private List<Alumno> alumnos = new ArrayList<>();

    public Curso(String materia, LocalTime horaInicio, LocalTime horaFin, String aula, Profesor profesor){
        this.materia = materia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.aula = aula;
        this.profesor = profesor;
    }

    public void agregarAlumno(Alumno alumno) {
        if (!alumnos.contains(alumno)) {
            alumnos.add(alumno);
            alumno.getCursos().add(this);
        }
    }
    
    public void quitarAlumno(Alumno alumno) {
        if (!alumnos.contains(alumno)) {
            throw new IllegalArgumentException("El alumno no está inscrito en este curso");
        }
        alumnos.remove(alumno);
        alumno.getCursos().remove(this);
    }
}
