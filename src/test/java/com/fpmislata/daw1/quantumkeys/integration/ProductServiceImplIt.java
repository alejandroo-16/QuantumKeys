package com.fpmislata.daw1.quantumkeys.integration;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.ProductServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.GenreDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.PlatformDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.ProductDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.GenreRepositoryImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.PlatformRepositoryImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.ProductRepositoryImpl;

public class ProductServiceImplIt {
    static private Connection dataBaseConnection;
    private ProductService productService = new ProductServiceImpl(
            new ProductRepositoryImpl(new ProductDaoImpl()),
            new GenreRepositoryImpl(new GenreDaoImpl()),
            new PlatformRepositoryImpl(new PlatformDaoImpl()));

    @BeforeAll
    static void setup() throws SQLException {
        dataBaseConnection = DataBaseConnection.getInstance("test").getConnection();
        DataBaseConnection.execute(dataBaseConnection, "sql/schema.sql");
        DataBaseConnection.execute(dataBaseConnection, "sql/data.sql");
        dataBaseConnection.setAutoCommit(false);

    }

    @AfterEach
    void rollback() throws SQLException {
        dataBaseConnection.rollback();
    }

    @Nested
    class FindByIdTests {
        @Test
        void findById_WithExistentId_ShouldReturnExactProduct() {
            Product expected = productService.findAllProducts().get(0);

            Product actual = productService.findById(1); // Deberia devolver Producto

            assertEquals(expected, actual);
        }

        @Test
        void findById_WithNonExistentId_ShouldReturnNull() {
            Product product = productService.findById(0); // Deberia devolver null

            assertNull(product);
        }
    }

    @Nested
    class FindByGenreTests {
        @Test
        void findByGenre_WithExistentGenre_ShouldReturnProducts() {
            List<Product> expected = productService.findAllProducts();

            List<Product> actual = productService.findByGenre("survival horror");

            assertEquals(expected, actual);
        }

        @Test
        void findByGenre_WithNonExistentGenre_ShouldReturnEmpty() {
            List<Product> products = productService.findByGenre("nonExistentGenre");

            assertTrue(products.isEmpty());
        }
    }

    @Nested
    class FindAllProductsTests {
        @Test
        void findAllProducts_WithProducts_ShouldReturnList() {
            List<Product> expected = List.of(productService.findById(1), productService.findById(2));

            List<Product> actual = productService.findAllProducts(); // Devuelve una lista de 2 productos

            assertEquals(expected, actual);
        }

        @Test
        void findAllProducts_WithNoProducts_ShouldReturnEmpty() throws SQLException {
            dataBaseConnection.prepareStatement("DELETE FROM product_genre;").execute();
            dataBaseConnection.prepareStatement("DELETE FROM product_platform;").execute();
            dataBaseConnection.prepareStatement("DELETE FROM product;").execute();

            List<Product> products = productService.findAllProducts();

            assertTrue(products.isEmpty());
        }

        @Nested
        class FindByPlatformTests {
            @Test
            void findByPlatform_WithExistentPlatform_ShouldReturnProducts() {
                List<Product> expected = productService.findAllProducts();

                List<Product> products = productService.findByPlatform("pc");

                assertEquals(expected, products);
            }

            @Test
            void findByPlatform_WithNonExistentPlatform_ShouldReturnEmpty() {
                List<Product> products = productService.findByPlatform("nonExistentPlatform");

                assertTrue(products.isEmpty());
            }
        }
    }
}
