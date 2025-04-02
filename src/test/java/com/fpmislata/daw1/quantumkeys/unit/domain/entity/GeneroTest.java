package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;

public class GeneroTest {

    @ParameterizedTest(name = "Genre::constructor - idGenero={0}, nombreGenero={1}") 
    @CsvSource({
        "1, Acción",
        "2, Aventura",
        "3, Rompecabezas"
    })
    void testConstructorGenre(int idGenero, String nombreGenero) {
        Genre genero = new Genre(idGenero, nombreGenero);

        assertAll(
            () -> assertEquals(idGenero, genero.getId()),
            () -> assertEquals(nombreGenero, genero.getName())
        );
    }
}
