package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import com.fpmislata.daw1.quantumkeys.domain.entity.User;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {
    User user;

    @BeforeEach
    void constructorSetup() {
        user = new User();
    }

    // Test para el constructor con parámetros
    @ParameterizedTest
    @CsvSource({
            "1, Alejandro, Monsalve, Cebrian, alejandroo16, alejandromonceb@gmail.com, Hola123, España, fotoalejandro.jpg",
            "2, Borja, Tejada, Rubio, borjita34, borjatejrub@gmail.com, borjaer34, España, fotoborja.jpg",
            "3, Alberto, Rubio, Perez, albertorubper@gmail.com, hgh5H56, España, ,"
    })
    void testConstructorUserWithParameters(int id_user, String person_name, String first_name, String last_name,
            String username, String email,
            String user_password, String country, String profile_picture) {

        User user = new User(
                id_user, person_name, first_name, last_name, username, email,
                user_password, country, profile_picture, null, "", "");

        assertEquals(id_user, user.getId_user());
        assertEquals(person_name, user.getPerson_name());
        assertEquals(first_name, user.getFirst_name());
        assertEquals(last_name, user.getLast_name());
        assertEquals(username, user.getUsername());
        assertEquals(email, user.getEmail());
        assertEquals(user_password, user.getUser_password());
        assertEquals(country, user.getCountry());
        assertEquals(profile_picture, user.getProfile_picture());
    }

    @ParameterizedTest(name = "[{index}] password={0}, expectedResult={1}")
    @CsvSource({
            "contraseña12345, contraseña12345", // Test para longitud válida
            "contraseña, contraseña", // test para logitud valida
            "contraseña123456789muylarga123456789, ", // test contraseña larga
            "12345, ", // test contraseña muy corta
            "$2a$someHashedPassword, $2a$someHashedPassword" // test para las contraseñas que estan encriptadas
    })
    void testUserValidPassword(String password, String expectedResult) {
        user.setUser_password(password);
        assertEquals(expectedResult, user.getUser_password());
    }

    @ParameterizedTest(name = "[{index}] name={0}, expectedResult={1}")
    @CsvSource({
            "Borja, Borja", // test nombre valido
            "Borja10, ", // test para nombre con numeros no se puede
            "10Borja, ", // test nombre no valido
            "Borja10Borja, " // test nombre no valido
    })
    void testUserValidName(String name, String expectedResult) {
        user.setPerson_name(name);
        assertEquals(expectedResult, user.getPerson_name());
    }

}
