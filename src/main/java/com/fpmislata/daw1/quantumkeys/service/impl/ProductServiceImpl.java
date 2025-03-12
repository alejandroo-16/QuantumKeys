package com.fpmislata.daw1.quantumkeys.service.impl;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fpmislata.daw1.quantumkeys.DAO.repository.ProductDAO;
import com.fpmislata.daw1.quantumkeys.entity.Genero;
import com.fpmislata.daw1.quantumkeys.entity.Product;
import com.fpmislata.daw1.quantumkeys.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductDAO productDAO;

    @Autowired
    public ProductServiceImpl(DataSource dataSource) {
        this.productDAO = new ProductDAO(dataSource);
    }

    @Override
    public Product findById(int id) {
        return null;
    }

    @Override
    public List<Product> findByGenero(Genero genero) {
        return null;
    }

    @Override
    public List<Product> obtainAllProducts() {
        return productDAO.obtainAllProducts();
    }
}
