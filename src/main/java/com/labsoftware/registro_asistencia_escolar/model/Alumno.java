package com.labsoftware.registro_asistencia_escolar.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "alumnos")
@Getter 
@Setter 
@NoArgsConstructor 
public class Alumno extends Usuario {
    @Column(nullable = false, unique = true)
    private Integer legajo;
    
    //Un alumno puede tener muchas asistencias
    @OneToMany(mappedBy = "alumno")
    private List<Asistencia> asistencias = new ArrayList<>();

    //Un alumno puede estar en muchos cursos
    @ManyToMany(mappedBy = "alumnos")
    private List<Curso> cursos = new ArrayList<>();

    public Alumno(String nombre, String apellido, String email, String dni, String password, Role role, Integer legajo){
        super(nombre, apellido, email, dni, password, role);
        this.legajo = legajo;
    }
}
