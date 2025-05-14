package com.fpmislata.daw1.quantumkeys.persistance.dao;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

public interface ProductDao {

    Product findById(int id);

    List<Product> findByGenre(String name);

    List<Product> findByPlatform(String name);

    List<Product> findBySearch(String search);

    List<Product> findAllProducts();
}