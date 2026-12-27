package com.josema.proyectofinal.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class UsuarioNormal extends Usuario {

    @Column(unique = true, nullable = false, length = 9)
    private String dni;

    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @OneToMany(mappedBy = "usuarioNormal")
    private List<Alerta> alertas = new ArrayList<>();

    @OneToMany (mappedBy = "usuarioNormal")
    private List<Adopcion> adopciones = new ArrayList<>();

}
