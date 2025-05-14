package com.fpmislata.daw1.quantumkeys.persistance.repository.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.ProductDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ProductRepository;

public class ProductRepositoryImpl implements ProductRepository {
    private final ProductDao productDao;

    public ProductRepositoryImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public Product findById(int id) {
        return productDao.findById(id);
    }

    @Override
    public List<Product> findAllProducts() {
        return productDao.findAllProducts();
    }

    @Override
    public List<Product> findByGenre(String name) {
        return productDao.findByGenre(name);
    }

    @Override
    public List<Product> findByPlatform(String name) {
        return productDao.findByPlatform(name);
    }

    @Override
    public List<Product> findBySearch(String search) {
        return productDao.findBySearch(search);
    }
}
