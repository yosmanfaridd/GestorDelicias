package com.gestordelicias.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "detallemovimientoinventario")
@Data
public class DetalleMovimientoInventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer iddetallemovimiento;

    @ManyToOne
    @JoinColumn(name = "idmovimiento")
    private MovimientoInventario movimiento;

    @ManyToOne
    @JoinColumn(name = "idinsumo")
    private Insumo insumo;

    private Double cantidad;
}
