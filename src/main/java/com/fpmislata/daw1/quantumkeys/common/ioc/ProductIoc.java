package com.fpmislata.daw1.quantumkeys.common.ioc;

import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.ProductServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.ProductDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.ProductDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.ProductRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.ProductRepositoryImpl;

public class ProductIoc {
    private static ProductService productService;
    private static ProductRepository productRepository;
    private static ProductDao productDao;

    public static ProductService createService() {
        if (productService == null) {
            productService = new ProductServiceImpl(createRepository(), GenreIoc.createRepository(),
                    PlatformIoc.createRepository());
        }
        return productService;
    }

    public static ProductRepository createRepository() {
        if (productRepository == null) {
            productRepository = new ProductRepositoryImpl(createDao());
        }
        return productRepository;
    }

    public static ProductDao createDao() {
        if (productDao == null) {
            productDao = new ProductDaoImpl();
        }
        return productDao;
    }
}
