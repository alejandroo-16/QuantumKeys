package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;

public class GenreTest {

    @ParameterizedTest(name = "Genre::constructor - id={0}, name={1}") 
    @CsvSource({
        "1, Acción",
        "2, Aventura",
        "3, Rompecabezas"
    })
    @DisplayName("Comprobación Constructor Genre()")



    void testConstructorGenre(int id, String name) {
        Genre genero = new Genre(id, name);

        assertAll(
            () -> assertEquals(id, genero.getId()),
            () -> assertEquals(name, genero.getName())
        );
    }
}
