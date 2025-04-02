package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClientTest {

    @ParameterizedTest
    @CsvSource({
            "1, Luke, Skywalker, Jedi, luke_sky, luke@jedi.com, useTheForce123, Tatooine, lightsaber.jpg, 1977-05-25, null",
            "2, Frodo, Baggins, Shire, frodo_ring, frodo@shire.net, precious789, Middle-earth, ringprofile.png, 1954-07-29, null",
            "3, Tony, Stark, Ironman, tony_stark, tony@starkindustries.com, imIronman2023, USA, ironman_profile.jpg, 1963-03-01, null"
    })
    @DisplayName("Test del constructor de Client con valores parametrizados")
    public void testClientConstructor(int id, String name, String firstName, String secondName, String userName,
                                      String email, String password, String country, String profilePicture,
                                      String birthdate, String cart) {
        // Act
        Client client = new Client(
                id,
                name,
                firstName,
                secondName,
                userName,
                email,
                password,
                country,
                profilePicture,
                LocalDate.parse(birthdate),
                null // Simplificación para el campo Cart
        );

        assertAll(
                () -> assertEquals(id, client.getId()),
                () -> assertEquals(name, client.getName()),
                () -> assertEquals(firstName, client.getLastName()),
                () -> assertEquals(secondName, client.getSecondLastName()),
                () -> assertEquals(userName, client.getUserName()),
                () -> assertEquals(email, client.getEmail()),
                () -> assertEquals(password, client.getPassword()),
                () -> assertEquals(country, client.getCountry()),
                () -> assertEquals(profilePicture, client.getProfilePicture()),
                () -> assertEquals(LocalDate.parse(birthdate), client.getBirthdate()),
                () -> assertEquals(null, client.getCart())  // Carrito simplificado a null
        );
    }
}