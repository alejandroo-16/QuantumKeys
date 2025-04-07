package com.fpmislata.daw1.quantumkeys.persistance.dao;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public interface ProductDao {
    List<Product> findAllProducts();

    Product findById(int id);

    List<Product> findByGenre(String name);

    List<Product> findByPlatform(String name);
}