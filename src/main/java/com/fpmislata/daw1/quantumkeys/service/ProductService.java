package com.fpmislata.daw1.quantumkeys.service;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.entity.Product;
import com.fpmislata.daw1.quantumkeys.entity.Genero;

public interface ProductService {

    Product findById(int id);

    List<Product> findByGenero(Genero genero);
    
    public List<Product> obtainAllProducts();
}
