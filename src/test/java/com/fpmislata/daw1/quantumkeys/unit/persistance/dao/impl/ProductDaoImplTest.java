package com.fpmislata.daw1.quantumkeys.unit.persistance.dao.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.ProductDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;

public class ProductDaoImplTest {
    static private Connection databaseConnection;
    static private ProductDaoImpl productDaoImpl;

    @BeforeAll
    static void setup() throws SQLException {
        databaseConnection = DataBaseConnection.getInstance("test").getConnection();
        DataBaseConnection.execute(databaseConnection, "sql/schema.sql");
        DataBaseConnection.execute(databaseConnection, "sql/data.sql");
        databaseConnection.setAutoCommit(false);
        productDaoImpl = new ProductDaoImpl();
    }

    @AfterEach
    void rollback() throws SQLException {
        databaseConnection.rollback();
    }

    @Nested
    class FindById {
        @Test
        void findById_WithExistentId_ShouldReturnProduct() {
            Product product = productDaoImpl.findById(1);

            assertAll(
                    () -> assertNotNull(product),
                    () -> assertEquals(1, product.getId()));
        }

        @Test
        void findById_WithNonExistentId_ShouldReturnNull() {
            Product product = productDaoImpl.findById(0);

            assertNull(product);
        }
    }

    @Nested
    class FindByGenre {
        @Test
        void findByGenre_WithExistentGenre_ShouldReturnProducts() {
            List<Product> products = productDaoImpl.findByGenre("roguelike"); // deberia devolver solo un juego

            assertAll(
                    () -> assertFalse(products.isEmpty()),
                    () -> assertTrue(products.size() == 1),
                    () -> assertEquals(productDaoImpl.findById(1).getId(), products.getFirst().getId()));
        }

        @Test
        void findByGenre_WithNonExistentGenre_ShouldReturnEmpty() {
            List<Product> products = productDaoImpl.findByGenre("nonExistentGenre"); // deberia devolver empty

            assertTrue(products.isEmpty());
        }
    }

    @Test
    void findAllProducts_ShouldReturnAllSavedProducts() {
        List<Product> products = productDaoImpl.findAllProducts(); // Deberia devolver dos productos (id 1 y 2)

        assertAll(
                () -> assertFalse(products.isEmpty()),
                () -> assertEquals(1, products.get(0).getId()),
                () -> assertEquals(2, products.get(1).getId()));
    }

    @Nested
    class FindByPlatform {
        @Test
        void findByPlatform_WithExistentPlatform_ShouldReturnAssociatedProducts() {
            List<Product> platforms = productDaoImpl.findByPlatform("xbox"); // Deberia devolver solo un producto (id 1)

            assertAll(
                    () -> assertFalse(platforms.isEmpty()),
                    () -> assertTrue(platforms.size() == 1),
                    () -> assertEquals(1, platforms.getFirst().getId()));
        }

        @Test
        void findByPlatform_WithNonExistentPlatform_ShouldReturnEmpty() {
            List<Product> products = productDaoImpl.findByPlatform("nonExistentPlatform");

            assertTrue(products.isEmpty());
        }
    }
}
