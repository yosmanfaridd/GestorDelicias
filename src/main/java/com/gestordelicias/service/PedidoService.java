package com.gestordelicias.service;

import com.gestordelicias.model.*;
import com.gestordelicias.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepo;

    @Autowired
    private DetallePedidoRepository detalleRepo;

    
    @Transactional
    public Pedido registrarPedido(Pedido pedido, List<DetallePedido> detalles) {
        Pedido guardado = pedidoRepo.save(pedido);

        for (DetallePedido d : detalles) {
            d.setPedido(guardado);
            detalleRepo.save(d);
        }

        return guardado;
    }
}
