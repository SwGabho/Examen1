package com.unibe.clientes.usuarios;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;

    @Column(nullable = false)
    private Boolean estado = true;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}
