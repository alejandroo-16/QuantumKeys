package com.fpmislata.daw1.quantumkeys.unit.persistance.dao.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

import org.junit.jupiter.api.*;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.UserDaoImpl;
import com.fpmislata.daw1.quantumkeys.persistance.database.DataBaseConnection;

public class UserDaoImplTest {

    private static UserDaoImpl userDaoImpl;
    private static Connection databaseConnection;

    @BeforeAll
    static void setup() throws SQLException {
        databaseConnection = DataBaseConnection.getInstance().getConnection();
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
            assertNotNull(user);
            assertEquals(1, user.getId_user());
        }

        @Test
        void givenNonExistingId_shouldReturnNull() {
            User user = userDaoImpl.findById(999);
            assertNull(user);
        }
    }

    @Nested
    class FindByUsernameTests {
        @Test
        void givenExistingUserName_shouldReturnUser() {
            User user = userDaoImpl.findByUsername("menganito123");
            assertNotNull(user);
            assertEquals("menganito123", user.getUsername());
        }

        @Test
        void givenNonExistingUserName_shouldReturnNull() {
            User user = userDaoImpl.findByUsername("usuarioInexistente");
            assertNull(user);
        }
    }

    @Nested
    class FindByEmailTests {
        @Test
        void givenExistingEmail_shouldReturnUser() {
            User user = userDaoImpl.findByEmail("menganito.sanchez@example.com");
            assertNotNull(user);
            assertEquals("menganito.sanchez@example.com", user.getEmail());
        }

        @Test
        void givenNonExistingEmail_shouldReturnNull() {
            User user = userDaoImpl.findByEmail("email@falso.com");
            assertNull(user);
        }
    }

    @Nested
    class CreateUserAndDeleteUserTests {

        @Test
        void givenUser_shouldBeCreatedAndCanBeFoundByUsername() {
            String rawPassword = "leomessi1234";

            User newUser = new User(
                    0,
                    "Lionel",
                    "Andres",
                    "Messi",
                    "LeoMessi",
                    "leomessi@gmail.com",
                    rawPassword,
                    "Argentina",
                    null,
                    LocalDate.of(1987, 6, 24),
                    "Male",
                    rawPassword);

            userDaoImpl.createUser(newUser);

            User storedUser = userDaoImpl.findByUsername("LeoMessi");
            assertNotNull(storedUser);
            assertEquals("LeoMessi", storedUser.getUsername());
            assertEquals(rawPassword, storedUser.getUser_password());
        }

        @Test
        void givenExistingUser_shouldBeDeletedSuccessfully() {
            User newUser = new User(
                    0,
                    "Lionel",
                    "Andres",
                    "Messi",
                    "LeoMessi",
                    "leomessi@gmail.com",
                    "leomessi1234",
                    "Argentina",
                    null,
                    LocalDate.of(1987, 6, 24),
                    "Male",
                    null);

            userDaoImpl.createUser(newUser);

            User storedUser = userDaoImpl.findByUsername("LeoMessi");
            assertNotNull(storedUser);

            boolean deleted = userDaoImpl.deleteUser(storedUser.getId_user());
            assertTrue(deleted);

            User deletedUser = userDaoImpl.findById(storedUser.getId_user());
            assertNull(deletedUser);
        }
    }

    @Nested
    class UpdateUserTests {

        @Test
        void givenExistingUser_whenUpdateUser_shouldPersistChanges() {
            User user = userDaoImpl.findById(1);
            assertNotNull(user);

            String oldEmail = user.getEmail();
            String newEmail = "nuevo.email@example.com";
            user.setEmail(newEmail);

            userDaoImpl.updateUser(user);

            User updatedUser = userDaoImpl.findById(1);
            assertNotNull(updatedUser);
            assertEquals(newEmail, updatedUser.getEmail());

            
            user.setEmail(oldEmail);
            userDaoImpl.updateUser(user);
        }
    }

    @Nested
    class VerifyCredentialsTests {

//        @Test
//        void givenCorrectCredentials_shouldReturnUser() {
//            User user = userDaoImpl.verifyCredentials("menganito123", "$2a$10$Wy5FsyeHULWXORoVvyZhguIxnDbEK8J2oDd6G1PL1S2WeF1OpW.BC");
//            assertNotNull(user);
//            assertEquals("menganito123", user.getUsername());
//        }

        @Test
        void givenIncorrectCredentials_shouldReturnNull() {
            User user = userDaoImpl.verifyCredentials("menganito123", "passwordIncorrecto");
            assertNull(user);
        }
    }

}
