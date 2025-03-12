package com.fpmislata.daw1.quantumkeys.service;

import com.fpmislata.daw1.quantumkeys.entity.Genero;
import com.fpmislata.daw1.quantumkeys.entity.Product;

import java.time.LocalDate;
import java.util.List;

public interface ProductService {
    Product findById(int id);

    List<Product> findByGenero(Genero genero);
}
