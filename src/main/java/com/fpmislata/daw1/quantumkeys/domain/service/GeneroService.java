package com.fpmislata.daw1.quantumkeys.domain.service;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genero;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public interface GeneroService {
    Genero findById(int id);
    List<Genero> findAll();
    List<Genero> findByProduct(Product product);
}
