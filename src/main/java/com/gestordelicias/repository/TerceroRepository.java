package com.gestordelicias.repository;

import com.gestordelicias.model.Tercero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TerceroRepository extends JpaRepository<Tercero, Integer> {
}
