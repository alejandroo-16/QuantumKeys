package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;
import com.fpmislata.daw1.quantumkeys.persistance.repository.GenreRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.PlatformRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ProductRepository;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final GenreRepository genreRepository;
    private final PlatformRepository platformRepository;

    public ProductServiceImpl(ProductRepository productRepository, GenreRepository genreRepository,
            PlatformRepository platformRepository) {
        this.productRepository = productRepository;
        this.genreRepository = genreRepository;
        this.platformRepository = platformRepository;
    }

    @Override
    public Product findById(int id) {
        Product product = productRepository.findById(id);
        if (product != null) {
            product.setGenres(genreRepository.findByProduct(id));
            product.setPlatforms(platformRepository.findByIdProduct(id));
        }
        return product;
    }

    @Override
    public List<Product> findByGenre(String name) {
        List<Product> products = productRepository.findByGenre(name.toLowerCase());
        if (!products.isEmpty()) {
            for (Product product : products) {
                product.setGenres(genreRepository.findByProduct(product.getId()));
                product.setPlatforms(platformRepository.findByIdProduct(product.getId()));
            }
        }
        return products;
    }

    @Override
    public List<Product> findAllProducts() {
        List<Product> products = productRepository.findAllProducts();
        if (!products.isEmpty()) {
            for (Product product : products) {
                product.setGenres(genreRepository.findByProduct(product.getId()));
                product.setPlatforms(platformRepository.findByIdProduct(product.getId()));
            }
        }
        return products;
    }

    @Override
    public List<Product> findByPlatform(String name) {
        List<Product> products = productRepository.findByPlatform(name.toLowerCase());
        if (!products.isEmpty()) {
            for (Product product : products) {
                product.setGenres(genreRepository.findByProduct(product.getId()));
                product.setPlatforms(platformRepository.findByIdProduct(product.getId()));
            }
        }
        return products;
    }
}
