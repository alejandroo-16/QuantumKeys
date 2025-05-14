package com.fpmislata.daw1.quantumkeys.integration;

import static org.junit.jupiter.api.Assertions.assertAll;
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

    private List<Genre> genresList = List.of(
            new Genre(1, "Survival Horror"),
            new Genre(2, "Roguelike"),
            new Genre(3, "Sandbox"),
            new Genre(4, "Third-person shooter"));

    private List<Platform> platformsList = List.of(
            new Platform(1, "PC",
                    "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"white\" class=\"bi bi-display\" viewBox=\"0 0 16 16\">\r\n"
                            + //
                            "  <path d=\"M0 4s0-2 2-2h12s2 0 2 2v6s0 2-2 2h-4q0 1 .25 1.5H11a.5.5 0 0 1 0 1H5a.5.5 0 0 1 0-1h.75Q6 13 6 12H2s-2 0-2-2zm1.398-.855a.76.76 0 0 0-.254.302A1.5 1.5 0 0 0 1 4.01V10c0 .325.078.502.145.602q.105.156.302.254a1.5 1.5 0 0 0 .538.143L2.01 11H14c.325 0 .502-.078.602-.145a.76.76 0 0 0 .254-.302 1.5 1.5 0 0 0 .143-.538L15 9.99V4c0-.325-.078-.502-.145-.602a.76.76 0 0 0-.302-.254A1.5 1.5 0 0 0 13.99 3H2c-.325 0-.502.078-.602.145\"/>\r\n"
                            + //
                            "</svg>"),
            new Platform(2, "Xbox",
                    "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"white\" class=\"bi bi-xbox\" viewBox=\"0 0 16 16\">\r\n"
                            + //
                            "  <path d=\"M7.202 15.967a8 8 0 0 1-3.552-1.26c-.898-.585-1.101-.826-1.101-1.306 0-.965 1.062-2.656 2.879-4.583C6.459 7.723 7.897 6.44 8.052 6.475c.302.068 2.718 2.423 3.622 3.531 1.43 1.753 2.088 3.189 1.754 3.829-.254.486-1.83 1.437-2.987 1.802-.954.301-2.207.429-3.239.33m-5.866-3.57C.589 11.253.212 10.127.03 8.497c-.06-.539-.038-.846.137-1.95.218-1.377 1.002-2.97 1.945-3.95.401-.417.437-.427.926-.263.595.2 1.23.638 2.213 1.528l.574.519-.313.385C4.056 6.553 2.52 9.086 1.94 10.653c-.315.852-.442 1.707-.306 2.063.091.24.007.15-.3-.319Zm13.101.195c.074-.36-.019-1.02-.238-1.687-.473-1.443-2.055-4.128-3.508-5.953l-.457-.575.494-.454c.646-.593 1.095-.948 1.58-1.25.381-.237.927-.448 1.161-.448.145 0 .654.528 1.065 1.104a8.4 8.4 0 0 1 1.343 3.102c.153.728.166 2.286.024 3.012a9.5 9.5 0 0 1-.6 1.893c-.179.393-.624 1.156-.82 1.404-.1.128-.1.127-.043-.148ZM7.335 1.952c-.67-.34-1.704-.705-2.276-.803a4 4 0 0 0-.759-.043c-.471.024-.45 0 .306-.358A7.8 7.8 0 0 1 6.47.128c.8-.169 2.306-.17 3.094-.005.85.18 1.853.552 2.418.9l.168.103-.385-.02c-.766-.038-1.88.27-3.078.853-.361.176-.676.316-.699.312a12 12 0 0 1-.654-.319Z\"/>\r\n"
                            + //
                            "</svg>"),
            new Platform(3, "PlayStation",
                    "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"white\" class=\"bi bi-playstation\" viewBox=\"0 0 16 16\">\r\n"
                            + //
                            "  <path d=\"M15.858 11.451c-.313.395-1.079.676-1.079.676l-5.696 2.046v-1.509l4.192-1.493c.476-.17.549-.412.162-.538-.386-.127-1.085-.09-1.56.08l-2.794.984v-1.566l.161-.054s.807-.286 1.942-.412c1.135-.125 2.525.017 3.616.43 1.23.39 1.368.962 1.056 1.356M9.625 8.883v-3.86c0-.453-.083-.87-.508-.988-.326-.105-.528.198-.528.65v9.664l-2.606-.827V2c1.108.206 2.722.692 3.59.985 2.207.757 2.955 1.7 2.955 3.825 0 2.071-1.278 2.856-2.903 2.072Zm-8.424 3.625C-.061 12.15-.271 11.41.304 10.984c.532-.394 1.436-.69 1.436-.69l3.737-1.33v1.515l-2.69.963c-.474.17-.547.411-.161.538.386.126 1.085.09 1.56-.08l1.29-.469v1.356l-.257.043a8.45 8.45 0 0 1-4.018-.323Z\"/>\r\n"
                            + //
                            "</svg>"),
            new Platform(4, "Nintendo",
                    "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"white\" class=\"bi bi-nintendo-switch\" viewBox=\"0 0 16 16\">\r\n"
                            + //
                            "  <path d=\"M9.34 8.005c0-4.38.01-7.972.023-7.982C9.373.01 10.036 0 10.831 0c1.153 0 1.51.01 1.743.05 1.73.298 3.045 1.6 3.373 3.326.046.242.053.809.053 4.61 0 4.06.005 4.537-.123 4.976-.022.076-.048.15-.08.242a4.14 4.14 0 0 1-3.426 2.767c-.317.033-2.889.046-2.978.013-.05-.02-.053-.752-.053-7.979m4.675.269a1.62 1.62 0 0 0-1.113-1.034 1.61 1.61 0 0 0-1.938 1.073 1.9 1.9 0 0 0-.014.935 1.63 1.63 0 0 0 1.952 1.107c.51-.136.908-.504 1.11-1.028.11-.285.113-.742.003-1.053M3.71 3.317c-.208.04-.526.199-.695.348-.348.301-.52.729-.494 1.232.013.262.03.332.136.544.155.321.39.556.712.715.222.11.278.123.567.133.261.01.354 0 .53-.06.719-.242 1.153-.94 1.03-1.656-.142-.852-.95-1.422-1.786-1.256\"/>\r\n"
                            + //
                            "  <path d=\"M3.425.053a4.14 4.14 0 0 0-3.28 3.015C0 3.628-.01 3.956.005 8.3c.01 3.99.014 4.082.08 4.39.368 1.66 1.548 2.844 3.224 3.235.22.05.497.06 2.29.07 1.856.012 2.048.009 2.097-.04.05-.05.053-.69.053-7.94 0-5.374-.01-7.906-.033-7.952-.033-.06-.09-.063-2.03-.06-1.578.004-2.052.014-2.26.05Zm3 14.665-1.35-.016c-1.242-.013-1.375-.02-1.623-.083a2.81 2.81 0 0 1-2.08-2.167c-.074-.335-.074-8.579-.004-8.907a2.85 2.85 0 0 1 1.716-2.05c.438-.176.64-.196 2.058-.2l1.282-.003v13.426Z\"/>\r\n"
                            + //
                            "</svg>"));

    @BeforeAll
    static void setup() throws SQLException {
        dataBaseConnection = DataBaseConnection.getInstance().getConnection();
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
            Product expected = productsList.get(0); // Produce con ID 1
            List<Genre> genresAssociated = List.of( // Sus generos asociados
                    genresList.get(0),
                    genresList.get(1));
            List<Platform> platformsAssociated = List.of( // Sus plataformas asociadas
                    platformsList.get(0),
                    platformsList.get(1));

            Product actual = productService.findById(1); // Deberia devolver Producto

            assertAll(
                    () -> assertEquals(expected, actual),
                    () -> assertEquals(genresAssociated, actual.getGenres()),
                    () -> assertEquals(platformsAssociated, actual.getPlatforms()));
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
            List<Product> expected = productsList;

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
            List<Product> expected = productsList;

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
                Product expected = productsList.get(0);

                List<Product> actual = productService.findByPlatform("xbox");

                assertAll(
                        () -> assertTrue(actual.size() == 1),
                        () -> assertEquals(expected, actual.get(0)));
            }

            @Test
            void findByPlatform_WithNonExistentPlatform_ShouldReturnEmpty() {
                List<Product> products = productService.findByPlatform("nonExistentPlatform");

                assertTrue(products.isEmpty());
            }
        }

        @Nested
        class FindBySearchTests {
            @Test
            void findBySearch_WithValidSearch_ShouldReturnProducts() {
                Product expected = productsList.get(0);

                List<Product> actual = productService.findBySearch("mine");

                assertEquals(expected, actual.get(0));
            }

            @Test
            void findBySearch_WithNonValidSearch_ShouldReturnProducts() {
                List<Product> products = productService.findBySearch("nonExistentSearch");

                assertNull(products);
            }
        }
    }
}
