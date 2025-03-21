package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genero;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ProductDAO;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductDAO productDAO;

    @Autowired
    public ProductServiceImpl(DataSource dataSource) {
        this.productDAO = new ProductDAO(dataSource);
    }

    @Override
    public Product findById(int id) {
        return productDAO.findById(id);
    }

    @Override
    public List<Product> findByGenero(Genero genero) {
        return null;
    }

    @Override
    public List<Product> findAllProducts() {
        return productDAO.findAllProducts();
    }
}
