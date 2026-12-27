package com.josema.proyectofinal.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String rutaImagen;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false, length = 1000)
    private String descripcion;

    @Column(nullable = false)
    private String ubicacion;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoAlerta estadoAlerta;

    @ManyToOne
    @JoinColumn(name = "usuario_normal_id",nullable = false)
    private UsuarioNormal usuarioNormal;

    @ManyToOne
    @JoinColumn(name = "ayuntamiento_id",nullable = false)
    private Ayuntamiento ayuntamientoAlerta;

    @ManyToOne
    @JoinColumn (name = "protectora_id")
    private Protectora protectora;

}
