package com.gestordelicias.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Insumo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private double cantidadActual;
    private double cantidadMinima;
}
