package com.josema.proyectofinal.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Protectora extends Usuario {

    @Column(nullable = false, unique = true, length = 9)
    private String cif;

    @OneToMany(mappedBy = "protectora")
    private List<Animal> animales = new ArrayList<>();

    @OneToMany(mappedBy = "protectoraConvenio")
    private List<Convenio> convenios = new ArrayList<>();

    @OneToMany(mappedBy = "protectora")
    private List<Alerta> alertas = new ArrayList<>();
}
