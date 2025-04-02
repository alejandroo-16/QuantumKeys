package com.fpmislata.daw1.quantumkeys.unit.persistance.dao.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.ProductDaoImpl;

@ExtendWith(MockitoExtension.class)
public class ProductDaoImplTest {

    @InjectMocks
    private ProductDaoImpl productDaoImpl;

    private final List<Product> productsList = productDaoImpl.findAllProducts();

    // No se como implementar los tests en el Dao de momento, ya que se tendria que simular tambien la conexion a la base de datos.

    // @Nested
    // class findById {
    //     @Test
    //     void givenExistentId_shouldReturnProduct() {
    //         Product productResult = productDaoImpl.findById(1);
    //         assertEquals(productsList.getFirst(), productResult);
    //     }

    //     @Test
    //     void givenNonExistentId_shouldReturnNull() {
    //         Product productResult = productDaoImpl.findById(1);
    //         assertNull(productResult);
    //     }
    // }

    // @Nested
    // class findByGenre {
    //     @Test
    //     void givenExistentGenre_shouldReturnProducts() {
    //         List<Product> productsResult = productDaoImpl.findByGenre("survival");
    //         assertEquals(productsList, productsResult);
    //     }

    //     @Test
    //     void givenNonExistentGenre_shouldReturnNull() {
    //         List<Product> productsResult = productDaoImpl.findByGenre("survival");
    //         assertNull(productsResult);
    //     }
    // }

    // @Nested
    // class findAllProducts {
    //     @Test
    //     void givenAllProducts_shouldReturnAll() {
    //         List<Product> productsResult = productDaoImpl.findAllProducts();
    //         assertEquals(productsList, productsResult);
    //     }
    // }
}
