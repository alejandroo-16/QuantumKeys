package com.fpmislata.daw1.quantumkeys.domain.service;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public interface ProductService {

    Product findById(int id);

    List<Product> findByGenre(Genre genero);
    
    List<Product> findAllProducts();
}
