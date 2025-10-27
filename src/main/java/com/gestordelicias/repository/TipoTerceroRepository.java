package com.gestordelicias.repository;

import com.gestordelicias.model.TipoTercero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoTerceroRepository extends JpaRepository<TipoTercero, Integer> {
}
