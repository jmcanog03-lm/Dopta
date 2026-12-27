package com.josema.proyectofinal.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String raza;

    private Double peso;

    @Column(nullable = false)
    private String tipo;

    private Integer edad;

    private String imagen;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoAnimal estadoAnimal;

    @ManyToOne
    @JoinColumn(name = "protectora_id", nullable = false)
    private Protectora protectora;

    @OneToMany(mappedBy = "animal")
    private List<Adopcion> adopciones = new ArrayList<>();

}
