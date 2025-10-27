package com.gestordelicias.service;

import com.gestordelicias.model.*;
import com.gestordelicias.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class MovimientoService {

    @Autowired
    private MovimientoInventarioRepository movimientoRepo;

    @Autowired
    private DetalleMovimientoInventarioRepository detalleRepo;

    @Autowired
    private InsumoRepository insumoRepo;

     
    @Transactional
    public MovimientoInventario registrarMovimiento(MovimientoInventario mov, List<DetalleMovimientoInventario> detalles) {
        MovimientoInventario guardado = movimientoRepo.save(mov);

        for (DetalleMovimientoInventario d : detalles) {
            d.setMovimiento(guardado);
            detalleRepo.save(d);

             
            Insumo ins = insumoRepo.findById(d.getInsumo().getIdinsumo()).orElseThrow();
            int signo = mov.getTipomovimiento().getSigno(); // 1 para entrada, -1 para salida
            ins.setCantidadactual(ins.getCantidadactual() + signo * d.getCantidad());
            insumoRepo.save(ins);
        }

        return guardado;
    }
}
