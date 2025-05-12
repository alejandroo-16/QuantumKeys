package com.fpmislata.daw1.quantumkeys.unit.persistance.dao.impl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import org.h2.engine.Database;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.GenreDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;

import static org.junit.jupiter.api.Assertions.*;

public class GenreDaoImplTest {
    static private GenreDaoImpl genreDaoImpl;
    static private Connection databaseConnection;

    @BeforeAll
    static void setup() throws SQLException{
        databaseConnection = DataBaseConnection.getInstance("test").getConnection();
        genreDaoImpl = new GenreDaoImpl();

        DataBaseConnection.execute(databaseConnection, "sql/schema.sql");
        DataBaseConnection.execute(databaseConnection, "sql/data.sql");
        databaseConnection.setAutoCommit(false); 
    }

    @AfterEach
    void rollback() throws SQLException{
        databaseConnection.rollback();
    }

    @Nested
    class TestFindById{
        @Test
        void givenExistingId_ShouldReturnGenre(){
            Genre genre = genreDaoImpl.findById(1);

            assertEquals(1,genre.getId());
        }

        @Test
        void givenNonExistingId_ShouldReturnNull(){
            Genre genre = genreDaoImpl.findById(0);

            assertNull(genre);
        }
    }

     @Nested
     class TestFindByAll {
         @Test
         void ShouldReturnAllGenres() {
             List<Genre> genres = genreDaoImpl.findAll();

             assertAll(
                     () -> assertFalse(genres.isEmpty()),
                     () -> assertEquals(1, genres.getFirst().getId()),
                     () -> assertEquals(2, genres.get(1).getId())
             );
         }
     }

     @Nested
     class TestFindByProduct{
         @Test
         void givenExistingProduct_ShouldReturnGenres() {
             List<Genre> genres = genreDaoImpl.findByProduct(1);

             assertAll(
                     () -> assertEquals(2, genres.size()),
                     () -> assertEquals(1, genres.getFirst().getId()),
                     () -> assertEquals(2, genres.get(1).getId())
             );
         }

         @Test
         void givenNonExistingProduct_ShouldReturnNull(){
             List<Genre> genres = genreDaoImpl.findByProduct(4);

             assertTrue(genres.isEmpty());
         }
     }

    @Nested
    class TestFindByGenre {
        @Test
        void givenExistingGenre_ShouldReturnGenre() {
            Genre genre = genreDaoImpl.findByGenre("Survival Horror");

            assertAll(
                    () -> assertEquals("Survival Horror",genre.getName())
            );
        }

        @Test
        void givenNonExistingGenre_ShouldReturnNull(){
            Genre genre = genreDaoImpl.findByGenre("RPG");

            assertNull(genre);
        }
    }



}


    

