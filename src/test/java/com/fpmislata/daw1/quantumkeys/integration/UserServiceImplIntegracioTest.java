package com.fpmislata.daw1.quantumkeys.integration;

import static org.junit.jupiter.api.Assertions.*;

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
            assertNotNull(user);
            assertEquals(1, user.getId_user());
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
        void givenExistingUsername_shouldReturnUser() {
            User user = userService.findByUsername("menganito123");

            assertAll(
                    () -> assertNotNull(user),
                    () -> assertEquals("menganito123", user.getUsername()));
        }

        @Test
        void givenNonExistingUsername_shouldReturnNull() {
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
        void givenValidUser_shouldCreateUser() {
            User userToCreate = new User();
            userToCreate.setPerson_name("Lionel");
            userToCreate.setFirst_name("Andres");
            userToCreate.setLast_name("Messi");
            userToCreate.setUsername("LeoMessi");
            userToCreate.setEmail("leomessi@gmail.com");
            userToCreate.setUser_password("leomessi1234");
            userToCreate.setConfirm_password("leomessi1234");
            userToCreate.setCountry("Argentina");
            userToCreate.setBirthdate(LocalDate.of(1987, 6, 24));

            User createdUser = userService.createUser(userToCreate);

            assertAll(
                    () -> assertNotNull(createdUser),
                    () -> assertEquals(userToCreate.getPerson_name(), createdUser.getPerson_name()),
                    () -> assertEquals(userToCreate.getFirst_name(), createdUser.getFirst_name()),
                    () -> assertEquals(userToCreate.getLast_name(), createdUser.getLast_name()),
                    () -> assertEquals(userToCreate.getUsername(), createdUser.getUsername()),
                    () -> assertEquals(userToCreate.getEmail(), createdUser.getEmail()),
                    () -> assertEquals(userToCreate.getCountry(), createdUser.getCountry()),
                    () -> assertEquals(userToCreate.getBirthdate(), createdUser.getBirthdate()),
                    () -> assertNotEquals("leomessi1234", createdUser.getUser_password()),
                    () -> assertNotNull(createdUser.getUser_password()));
        }

        @Test
        void givenCreatedUser_shouldDeleteUser() {
            User userToCreate = new User();
            userToCreate.setPerson_name("Lionel");
            userToCreate.setFirst_name("Andres");
            userToCreate.setLast_name("Messi");
            userToCreate.setUsername("LeoMessiDel");
            userToCreate.setEmail("leomessidel@gmail.com");
            userToCreate.setUser_password("leomessi1234");
            userToCreate.setConfirm_password("leomessi1234");
            userToCreate.setCountry("Argentina");
            userToCreate.setBirthdate(LocalDate.of(1987, 6, 24));

            userService.createUser(userToCreate);

            User createdUserFromDb = userService.findByUsername(userToCreate.getUsername());
            assertNotNull(createdUserFromDb, "El usuario creado debería estar en la base de datos");
            int createdUserId = createdUserFromDb.getId_user();

            assertTrue(createdUserId > 0, "El id del usuario debe ser mayor que 0");

            boolean deleted = userService.deleteUser(createdUserId);
            assertTrue(deleted, "El usuario debería haberse borrado correctamente");

            User deletedUser = userService.findById(createdUserId);
            assertNull(deletedUser);
        }
    }
}
