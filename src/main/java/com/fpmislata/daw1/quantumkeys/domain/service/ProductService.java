package com.fpmislata.daw1.quantumkeys.domain.service;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genero;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public interface ProductService {

    Product findById(int id);

    List<Product> findByGenero(Genero genero);
    
    public List<Product> findAllProducts();
}
