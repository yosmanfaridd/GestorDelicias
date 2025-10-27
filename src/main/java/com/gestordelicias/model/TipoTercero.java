package com.gestordelicias.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tipotercero")
@Data
public class TipoTercero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idtipotercero;
    private String descripcion;
}
