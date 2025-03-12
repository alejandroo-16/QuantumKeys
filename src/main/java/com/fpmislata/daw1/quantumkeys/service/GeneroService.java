package com.fpmislata.daw1.quantumkeys.service;

import com.fpmislata.daw1.quantumkeys.entity.Genero;
import com.fpmislata.daw1.quantumkeys.entity.Product;

import java.util.List;

public interface GeneroService {
    Genero findById(int id);
    List<Genero> findAll();
    List<Genero> findByProduct(Product product);
}
