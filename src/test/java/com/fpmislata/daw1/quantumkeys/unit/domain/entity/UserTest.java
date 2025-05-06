package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {
    User user;

    @BeforeEach
    void constructorSetup() {
        user = new User();
    }

    @ParameterizedTest
    @CsvSource({
            "1, Alejandro, Monsalve, Cebrian, alejandroo16, alejandromonceb@gmail.com, Hola123, España, fotoalejandro.jpg, 2005-01-16",
            "2, Borja, Tejada, Rubio, borjita34, borjatejrub@gmail.com, borjaer34, España, fotoborja.jpg, 2004-03-03",
            "3, Alberto, Rubio, , Perez, albertorubper@gmail.com, hgh5H56, España, , 2000-12-12"
    })
    void testConstructorUserWithParameters(int id, String name, String lastName, String secondLastName, String userName,
            String email, String password, String country, String profilePicture, String birthdate) {

        User user = new User(
                id, name, lastName, secondLastName, userName, email,
                password, country, profilePicture, LocalDate.parse(birthdate));

        assertEquals(id, user.getId());
        assertEquals(name, user.getName());
        assertEquals(lastName, user.getLastName());
        assertEquals(secondLastName, user.getSecondLastName());
        assertEquals(userName, user.getUserName());
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
        assertEquals(country, user.getCountry());
        assertEquals(profilePicture, user.getProfilePicture());
        assertEquals(LocalDate.parse(birthdate), user.getBirthdate());
    }

    @ParameterizedTest(name="[{index}] password={0}, expectedResult={1}")
    @CsvSource({
            "contraseña12345, contraseña12345", // 15 caracteres - Bien
            "contraseña, ", // 10 caracteres - Muy corta
            "contraseña123456789muylarga123456789, " // 36 caracteres - Muy larga
    })
    void testValidPassword(String password, String expectedResult) {
        user.setPassword(password);
        assertEquals(user.getPassword(), expectedResult);
    }

    @ParameterizedTest(name="[{index}] name={0}, expectedResult{1}")
    @CsvSource({
        "Borja, Borja",
        "Borja10, ",
        "10Borja, ",
        "Borja10Borja, "
    })
    void testValidName(String name, String expectedResult) {
        user.setName(name);
        assertEquals(user.getName(), expectedResult);
    }
}
