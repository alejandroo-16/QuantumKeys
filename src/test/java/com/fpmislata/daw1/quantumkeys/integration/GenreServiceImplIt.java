package com.fpmislata.daw1.quantumkeys.integration;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.GenreService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.GenreServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.GenreDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.GenreRepositoryImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GenreServiceImplIt {
    private final static Genre GENRE = new Genre(1,"Survival Horror");
    private List<Genre> genresList = List.of(
            new Genre(1, "Survival Horror"),
            new Genre(2, "Roguelike"),
            new Genre(3, "Sandbox"),
            new Genre(4, "Third-person shooter"));
    private final List<Product> productsList = List.of(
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
    static private Connection dataDaseConnection;
    private final GenreService genreService = new GenreServiceImpl(
                                        new GenreRepositoryImpl(
                                        new GenreDaoImpl(

                                        )));

    @BeforeAll
    static void setup() throws SQLException{
        dataDaseConnection = DataBaseConnection.getInstance().getConnection();
        DataBaseConnection.execute(dataDaseConnection,"sql/schema.sql");
        DataBaseConnection.execute(dataDaseConnection,"sql/data.sql");
        dataDaseConnection.setAutoCommit(false);
    }

    @AfterEach
    void rollback() throws SQLException{
        dataDaseConnection.rollback();
    }

    @Nested
    class FindById{
        @Test
        void givenExistingId_shouldReturnGenre(){

            Genre genre = genreService.findById(1);
            assertEquals(GENRE,genre);

        }

        @Test
        void givenNonExistingId_shouldReturnNull(){
            Genre genre = genreService.findById(0);
            assertNull(genre);

        }
    }

    @Nested
    class FindAll{
        @Test
        void findAllGenres_WithGenres_ShouldReturnList(){
            List<Genre> expected = genresList;
            List<Genre> actual = genreService.findAll();
            assertEquals(expected,actual);



        }

        @Test
        void findAllGenres_WithNoGenres_ShouldReturnEmpty() throws SQLException{
            dataDaseConnection.prepareStatement("DELETE FROM product_genre;").execute();
            dataDaseConnection.prepareStatement("DELETE FROM genre;").execute();
            List<Genre>genres = genreService.findAll();
            assertTrue(genres.isEmpty());

        }
    }

    @Nested
    class FindByProduct{
        @Test
        void givenProductWithNoGenre_ShouldReturnEmptyList(){
            Product product = new Product(3, 3.99, "NewGame",
                    "NewStudio", "PC", "url",
                    "url", "desc", "specs",
                    "specs", 10.99, 5.99,
                    java.time.LocalDate.now(), "url");

            List<Genre> genres = genreService.findByProduct(product);

            assertTrue(genres.isEmpty());



        }

       @Test
        void givenProductWithManyGenres_shouldReturnListWithManyGenres(){
           Product product = productsList.getFirst();
           List<Genre> expectedGenres = List.of(genresList.get(0), genresList.get(1));
           List<Genre> actualGenres = genreService.findByProduct(product);
           assertEquals(expectedGenres, actualGenres);

       }
    }

    @Nested
    class FindByGenre{
        @Test
        void givenExistingGenreName_shouldReturnGenre(){
            Genre expected = genresList.getFirst();
            Genre actual = genreService.findByGenre("Survival Horror");
            assertEquals(expected, actual);

        }

        @Test
        void givenNonExistingGenreName_shouldReturnNull(){
            String genreName = "NonExistingGenre";
            Genre actual = genreService.findByGenre(genreName);
            assertNull(actual);
        }
    }

}
