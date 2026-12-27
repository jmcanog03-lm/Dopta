package com.josema.proyectofinal.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Inheritance (strategy = InheritanceType.JOINED)
@Data 
@NoArgsConstructor 
public abstract class Usuario {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column (nullable = false)
    private String nombre;


    @Column (nullable = false)
    private String password;

    @Column (nullable = false , unique = true)
    private String email;



}
