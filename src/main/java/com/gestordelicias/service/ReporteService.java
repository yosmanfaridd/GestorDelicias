package com.gestordelicias.service;

import com.gestordelicias.model.Insumo;
import com.gestordelicias.repository.InsumoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReporteService {

    @Autowired
    private InsumoRepository insumoRepo;

     
    public List<Insumo> obtenerStock() {
        return insumoRepo.findAll();
    }
}
