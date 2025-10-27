package com.gestordelicias.repository;

import com.gestordelicias.model.DetalleMovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleMovimientoInventarioRepository extends JpaRepository<DetalleMovimientoInventario, Integer> {
}
