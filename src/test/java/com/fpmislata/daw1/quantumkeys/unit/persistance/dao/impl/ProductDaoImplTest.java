package com.fpmislata.daw1.quantumkeys.unit.persistance.dao.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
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

    private List<Product> productsList = List.of(
            new Product(
                    1,
                    4.9,
                    "Minecraft",
                    "GameWorld",
                    "PC",
                    "/img/frontpage/minecraft-java-bedrock-edition-java-bedrock-edition-pc-juego-cover.jpg",
                    "/img/developer/Mojang.png",
                    "Minecraft es un videojuego de mundo abierto y tipo sandbox desarrollado por Mojang Studios. Se lanzó en 2011 y se ha convertido en uno de los juegos más populares de la historia. Su jugabilidad se basa en la exploración, la construcción, la supervivencia y la creatividad dentro de un mundo generado de manera procedural y compuesto por bloques.",
                    "4GB RAM, GTX 660, 20GB Storage",
                    "8GB RAM, GTX 1080, 50GB Storage",
                    14.99,
                    9.99,
                    LocalDate.of(2023, 10, 1),
                    "/img/gameplay/Minecraft/"),
            new Product(
                    2,
                    4.99,
                    "GTAVI",
                    "Star Games",
                    "PC",
                    "/img/frontpage/grand-theft-auto-vi_portada.jpg",
                    "/img/developer/Rockstar.png",
                    "El juego se desarrolla en el estado ficticio de Leonida, inspirado en Florida, y su ciudad principal es Vice City, una representación ficticia de Miami. Esta ubicación ya fue escenario en títulos anteriores como Grand Theft Auto: Vice City (2002). La trama sigue a Lucia, la primera protagonista femenina en la saga desde los juegos en 2D, y a su compañero masculino, en una narrativa que recuerda a la historia de Bonnie y Clyde.",
                    "8GB RAM, GTX 1050, 50GB Storage",
                    "16GB RAM, RTX 2070, 100GB Storage",
                    19.99,
                    14.99,
                    LocalDate.of(2022, 5, 15),
                    "/img/gameplay/GTAVI/"));

    @BeforeAll
    static void setup() throws SQLException {
        databaseConnection = DataBaseConnection.getInstance().getConnection();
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
            Product expected = productsList.get(0);

            Product actual = productDaoImpl.findById(1);

            assertEquals(expected, actual);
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
            List<Product> expected = productsList;

            List<Product> actual = productDaoImpl.findByGenre("survival horror"); // deberia devolver dos productos

            assertEquals(expected, actual);
        }

        @Test
        void findByGenre_WithNonExistentGenre_ShouldReturnEmpty() {
            List<Product> products = productDaoImpl.findByGenre("nonExistentGenre"); // deberia devolver empty

            assertTrue(products.isEmpty());
        }
    }

    @Test
    void findAllProducts_ShouldReturnAllSavedProducts() {
        List<Product> expected = productsList;

        List<Product> actual = productDaoImpl.findAllProducts(); // Deberia devolver dos productos (id 1 y 2)

        assertEquals(expected, actual);
    }

    @Nested
    class FindByPlatform {
        @Test
        void findByPlatform_WithExistentPlatform_ShouldReturnAssociatedProducts() {
            Product expected = productsList.get(1);

            List<Product> actual = productDaoImpl.findByPlatform("playstation"); // Deberia devolver solo un producto

            assertEquals(expected, actual.get(0));
        }

        @Test
        void findByPlatform_WithNonExistentPlatform_ShouldReturnEmpty() {
            List<Product> products = productDaoImpl.findByPlatform("nonExistentPlatform");

            assertTrue(products.isEmpty());
        }
    }

    @Nested
    class FindBySearchTests {
        @Test
        void findBySearch_WithValidSearch_ShouldReturnProducts() {
            Product expected = productsList.get(0);

            List<Product> actual = productDaoImpl.findBySearch("mine");

            assertEquals(expected, actual.get(0));
        }

        @Test
        void findBySearch_WithNonValidSearch_ShouldReturnProducts() {
            List<Product> products = productDaoImpl.findBySearch("nonExistentSearch");

            assertTrue(products.isEmpty());
        }
    }
}
