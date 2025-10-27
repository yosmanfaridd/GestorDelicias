package com.gestordelicias.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "detallepedido")
@Data
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer iddetallepedido;

    @ManyToOne
    @JoinColumn(name = "idpedido")
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "idinsumo")
    private Insumo insumo;

    private Double cantidadsolicitada;
}
