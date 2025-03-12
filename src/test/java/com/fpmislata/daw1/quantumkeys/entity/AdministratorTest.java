package com.fpmislata.daw1.quantumkeys.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdministratorTest {

        @ParameterizedTest
        @CsvSource({
                "1, Paco, Martinez, Soria, paco_soria, paco@example.com, contrasenyaPaco, España, profile_paco.jpg, 1978-03-15, null",
                "2, María, Gómez, López, la_maria, maria@example.com, meEncantaElJamón, España, mariaprofile.jpg, 1992-06-07, null",
                "3, Manolo, ElDelBombo, Llopis, manolo_bombo, manolo@example.com, vivaElFutbol, España, bombomanolo.jpg, 1965-10-30, null"
        })
        @DisplayName("Test del constructor de Administrator con valores parametrizados")
        public void testAdministratorConstructor(int id, String name, String lastName, String secondLastName,
                        String userName, String email, String password, String country, String profilePicture,
                        String birthdate, String products) {
                // Act
                // Arrange
                Administrator admin = new Administrator(
                                id,
                                name,
                                lastName,
                                secondLastName,
                                userName,
                                email,
                                password,
                                country,
                                profilePicture,
                                LocalDate.parse(birthdate),
                                null // Usamos null como una simplificación para la lista de productos
                );

                // Assert
                assertAll(
                                () -> assertEquals(id, admin.getId()),
                                () -> assertEquals(name, admin.getName()),
                                () -> assertEquals(lastName, admin.getLastName()),
                                () -> assertEquals(secondLastName, admin.getSecondLastName()),
                                () -> assertEquals(userName, admin.getUserName()),
                                () -> assertEquals(email, admin.getEmail()),
                                () -> assertEquals(password, admin.getPassword()),
                                () -> assertEquals(country, admin.getCountry()),
                                () -> assertEquals(profilePicture, admin.getProfilePicture()),
                                () -> assertEquals(LocalDate.parse(birthdate), admin.getBirthdate()),
                                () -> assertEquals(null, admin.getProducts()));
        }
}