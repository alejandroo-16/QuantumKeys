package com.fpmislata.daw1.quantumkeys.unit.persistance.dao.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.UserDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;

public class UserDaoImplTest {
    private static UserDaoImpl userDaoImpl;
    private static Connection databaseConnection;

    @BeforeAll
    static void setup() throws SQLException {
        databaseConnection = DataBaseConnection.getInstance("test").getConnection();
        DataBaseConnection.execute(databaseConnection, "sql/schema.sql");
        DataBaseConnection.execute(databaseConnection, "sql/data.sql");
        databaseConnection.setAutoCommit(false);
        userDaoImpl = new UserDaoImpl();
    }

    @AfterEach
    void rollback() throws SQLException {
        databaseConnection.rollback();
    }

    @Nested
    class FindByIdTests {
        @Test
        void givenExistingId_shouldReturnUser() {
            User user = userDaoImpl.findById(1);

            assertEquals(1, user.getId());
        }

        @Test
        void givenNonExistingId_shouldReturnNull() {
            User user = userDaoImpl.findById(0);
            assertNull(user);
        }
    }

    @Nested
    class FindByUsernameTests {
        @Test
        void givenExistinguserName_shouldReturnUser() {
            User user = userDaoImpl.findByUsername("menganito123");

            assertAll(
                    () -> assertNotNull(user),
                    () -> assertEquals("menganito123", user.getUserName()));
        }

        @Test
        void givenNonExistinguserName_shouldReturnNull() {
            User user = userDaoImpl.findByUsername("paco");

            assertNull(user);
        }
    }

    @Nested
    class FindByEmailTests {
        @Test
        void givenExistingEmail_shouldReturnUser() {
            User user = userDaoImpl.findByEmail("menganito.sanchez@example.com");

            assertAll(
                    () -> assertNotNull(user),
                    () -> assertEquals("menganito.sanchez@example.com", user.getEmail()));
        }

        @Test
        void givenNonExistingEmail_shouldReturnNull() {
            User user = userDaoImpl.findByEmail("123@gmail.com");

            assertNull(user);
        }
    }

    @Nested
    class CreateUserTestAndDeleteUserTest {
        @Test
        void givenNonExistingUser_shouldCreateUser() {
            User user1 = new User(10, "Lionel", "Andres", "Messi", "LeoMessi", "leomessi@gmail.com", "leomessi1234",
                    "Argentina", null, LocalDate.of(1987, 6, 24));
            User user = userDaoImpl.createUser(user1);

            assertAll(
                    () -> assertNotNull(user),
                    () -> assertEquals(user1.getName(), user.getName()),
                    () -> assertEquals(user1.getUserName(), user.getUserName()),
                    () -> assertEquals(user1.getLastName(), user.getLastName()),
                    () -> assertEquals(user1.getSecondLastName(), user.getSecondLastName()),
                    () -> assertEquals(user1.getEmail(), user.getEmail()),
                    () -> assertEquals(user1.getPassword(), user.getPassword()),
                    () -> assertEquals(user1.getCountry(), user.getCountry()),
                    () -> assertEquals(user1.getBirthdate(), user.getBirthdate()));
        }

        @Test
        void givenExistingId_shouldDeleteUser() {
            User user1 = new User(10, "Lionel", "Andres", "Messi", "LeoMessi", "leomessi@gmail.com", "leomessi1234",
                    "Argentina", null, LocalDate.of(1987, 6, 24));
            User user = userDaoImpl.createUser(user1);

            userDaoImpl.deleteUser(user.getId());

            assertNull(userDaoImpl.findById(user.getId()));
        }

    }

}
