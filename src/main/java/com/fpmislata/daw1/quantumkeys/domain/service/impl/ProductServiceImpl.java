package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;
import com.fpmislata.daw1.quantumkeys.persistance.repository.GenreRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ProductRepository;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final GenreRepository genreRepository;

    public ProductServiceImpl(ProductRepository productRepository, GenreRepository genreRepository) {
        this.productRepository = productRepository;
        this.genreRepository = genreRepository;
    }

    @Override
    public Product findById(int id) {
        Product product = productRepository.findById(id);
        if (product != null) {
            product.setGenres(genreRepository.findByProduct(id));
        }
        return product;
    }

    @Override
    public List<Product> findByGenre(String name) {
        return productRepository.findByGenre(name.toLowerCase());
    }

    @Override
    public List<Product> findAllProducts() {
        return productRepository.findAllProducts();
    }
}
