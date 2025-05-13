package com.fpmislata.daw1.quantumkeys.integration;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class GenreServiceImplIt {
    static private Connection dataDaseConnection;
    private GenreService genreService = new GenreServiceImpl(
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

//    @Nested
//    class FindById{
//        @Test
//        void givenExistingId_shouldReturnGenre(){
//            Genre expected = new Genre();
//            Genre actual = genreService.findById(1);
//
//            assertEquals(expected,actual);
//        }
//
//        @Test
//        void givenNonExistingId_shouldReturnNull(){
//        Genre genre = genreService.findById(0);
//
//        assertNull(genre);
//
//        }
//    }

}
