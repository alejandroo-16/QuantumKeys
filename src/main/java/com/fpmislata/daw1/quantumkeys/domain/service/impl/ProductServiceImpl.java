package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ProductRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.ProductRepositoryImpl;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl() {
        this.productRepository = new ProductRepositoryImpl();
    }

    @Override
    public Product findById(int id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> findByGenre(Genre genero) {
        return productRepository.findByGenre(genero.getIdGenero());
    }

    @Override
    public List<Product> findAllProducts() {
        return productRepository.findAllProducts();
    }
}
