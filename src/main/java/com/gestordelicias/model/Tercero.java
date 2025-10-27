package com.gestordelicias.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Tercero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tipo;  
    private String telefono;
    private String email;
}
