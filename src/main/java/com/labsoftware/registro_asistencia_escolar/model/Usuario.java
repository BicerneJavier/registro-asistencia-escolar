package com.labsoftware.registro_asistencia_escolar.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)  
    private String nombre;

    @Column(nullable = false, length = 30)
    private String apellido;

    //No pueden existir usuarios con el mismo email
    @Column(nullable = false, unique = true, length = 50) 
    private String email;

    //No pueden existir usuarios con el mismo dni
    @Column(nullable = false, unique = true, length = 8) 
    private String dni;

    @Column(nullable = false, length = 100)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    public Usuario(String nombre, String apellido, String email, String dni, String password, Role role){
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.dni = dni;
        this.password = password;
        this.role = role;
    }
}
