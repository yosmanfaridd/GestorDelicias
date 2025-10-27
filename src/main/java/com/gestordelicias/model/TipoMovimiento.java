package com.gestordelicias.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tipomovimiento")
@Data
public class TipoMovimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idtipomovimiento;
    private String descripcion;
    private Integer signo;
}
