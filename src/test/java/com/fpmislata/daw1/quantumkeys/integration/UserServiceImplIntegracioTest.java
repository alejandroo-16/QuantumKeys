package com.fpmislata.daw1.quantumkeys.integration;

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
import com.fpmislata.daw1.quantumkeys.domain.service.UserService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.UserServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.UserDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.UserRepositoryImpl;

public class UserServiceImplIntegracioTest {
    static private Connection dataBaseConnection;
    private UserService userService = new UserServiceImpl(new UserRepositoryImpl(new UserDaoImpl()));

    @BeforeAll
    static void setup() throws SQLException {
        dataBaseConnection = DataBaseConnection.getInstance().getConnection();
        DataBaseConnection.execute(dataBaseConnection, "sql/schema.sql");
        DataBaseConnection.execute(dataBaseConnection, "sql/data.sql");
        dataBaseConnection.setAutoCommit(false);

    }

    @AfterEach
    void rollback() throws SQLException {
        dataBaseConnection.rollback();
    }


    @Nested
    class FindByIdTests {
        @Test
        void givenExistingId_shouldReturnUser() {
            User user = userService.findById(1);

            assertEquals(1, user.getId());
        }

        @Test
        void givenNonExistingId_shouldReturnNull() {
            User user = userService.findById(0);
            assertNull(user);
        }
    }

    @Nested
    class FindByUsernameTests {
        @Test
        void givenExistinguserName_shouldReturnUser() {
            User user = userService.findByUsername("menganito123");

            assertAll(
                    () -> assertNotNull(user),
                    () -> assertEquals("menganito123", user.getUserName()));
        }

        @Test
        void givenNonExistinguserName_shouldReturnNull() {
            User user = userService.findByUsername("paco");

            assertNull(user);
        }
    }

    @Nested
    class FindByEmailTests {
        @Test
        void givenExistingEmail_shouldReturnUser() {
            User user = userService.findByEmail("menganito.sanchez@example.com");

            assertAll(
                    () -> assertNotNull(user),
                    () -> assertEquals("menganito.sanchez@example.com", user.getEmail()));
        }

        @Test
        void givenNonExistingEmail_shouldReturnNull() {
            User user = userService.findByEmail("123@gmail.com");

            assertNull(user);
        }
    }

    @Nested
    class CreateUserTestAndDeleteUserTest {
        @Test
        void givenNonExistingUser_shouldCreateUser() {
            User user1 = new User(10, "Lionel", "Andres", "Messi", "LeoMessi", "leomessi@gmail.com", "leomessi1234",
                    "Argentina", null, LocalDate.of(1987, 6, 24));
            User user = userService.createUser(user1);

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
            User user = userService.createUser(user1);

            userService.deleteUser(user.getId());

            assertNull(userService.findById(user.getId()));
        }

    }

}
