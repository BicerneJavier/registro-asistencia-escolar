package com.labsoftware.registro_asistencia_escolar.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "profesores")
@Getter
@Setter
@NoArgsConstructor
public class Profesor extends Usuario {
    @Column(nullable = false)
    private String especialidad;

    //Un profesor puede dictar varios cursos
    @OneToMany(mappedBy = "profesor")
    private List<Curso> cursos = new ArrayList<>();

    public Profesor(String nombre, String apellido, String email, String dni, String password, Role role, String especialidad){
        super(nombre, apellido, email, dni, password, role);
        this.especialidad = especialidad;
    }
}
