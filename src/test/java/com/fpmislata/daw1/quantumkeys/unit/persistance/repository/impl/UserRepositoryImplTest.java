package com.fpmislata.daw1.quantumkeys.unit.persistance.repository.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.UserDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.UserRepositoryImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserRepositoryImplTest {

    @Mock
    private UserDao userDao;

    @InjectMocks
    private UserRepositoryImpl userRepository;

    @Nested
    @DisplayName("Tests for findById method")
    class FindByIdTests {
        @Test
        @DisplayName("Given an existing ID should return user")
        void givenExistingId_ShouldReturnUser() {
            User user = new User();
            when(userDao.findById(1)).thenReturn(user);

            User userResult = userRepository.findById(1);

            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non-existing ID should return null")
        void givenNonExistingId_ShouldReturnNull() {
            when(userDao.findById(1000)).thenReturn(null);

            User user = userRepository.findById(1000);

            assertNull(user);
        }
    }

    @Nested
    @DisplayName("Tests for findByEmail method")
    class FindByEmailTests {
        @Test
        @DisplayName("Given an existing email should return user")
        void givenExistingEmail_ShouldReturnUser() {
            User user = new User();
            when(userDao.findByEmail("holasdjad@gjs.com")).thenReturn(user);

            User userResult = userRepository.findByEmail("holasdjad@gjs.com");

            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non-existing email should return null")
        void givenNonExistingEmail_ShouldReturnNull() {
            when(userDao.findByEmail("holasdjad")).thenReturn(null);

            User user = userRepository.findByEmail("holasdjad");

            assertNull(user);
        }
    }

    @Nested
    @DisplayName("Tests for findByUsername method")
    class FindByUsernameTests {
        @Test
        @DisplayName("Given an existing username should return user")
        void givenExistingUsername_ShouldReturnUser() {
            User user = new User();
            when(userDao.findByUsername("pepe45")).thenReturn(user);

            User userResult = userRepository.findByUsername("pepe45");

            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non-existing username should return null")
        void givenNonExistingUsername_ShouldReturnNull() {
            when(userDao.findByUsername("45b")).thenReturn(null);

            User user = userRepository.findByUsername("45b");

            assertNull(user);
        }
    }

    @Nested
    @DisplayName("Tests for createUser method")
    class CreateUserTests {
        @Test
        @DisplayName("Given valid user data should create user")
        void givenCorrectDataUser_ShouldCreateUser() {
            User user = new User();
            when(userDao.createUser(user)).thenReturn(user);

            User userResult = userRepository.createUser(user);

            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given null user data, should return null")
        void givenNullUser_ShouldReturnNull() {
            User user = null;
            when(userDao.createUser(user)).thenReturn(null);

            User result = userRepository.createUser(user);

            assertNull(result);
        }
    }

    @Test
    @DisplayName("Given a valid user ID should delete user")
    void givenValidUserId_ShouldDeleteUser() {
        userRepository.deleteUser(1);

        verify(userDao).deleteUser(1);
    }

    @Nested
    @DisplayName("Tests for updateUser method")
    class UpdateUserTests {
        @Test
        @DisplayName("Given valid user should update user")
        void givenValidUser_ShouldUpdateUser() {
            User user = new User();
            doNothing().when(userDao).updateUser(user);

            userRepository.updateUser(user);

            verify(userDao).updateUser(user);
        }
    }

    @Nested
    @DisplayName("Tests for verifyCredentials method")
    class VerifyCredentialsTests {
        @Test
        @DisplayName("Given valid username and password should return user")
        void givenValidCredentials_ShouldReturnUser() {
            User user = new User();
            when(userDao.verifyCredentials("username", "password")).thenReturn(user);

            User result = userRepository.verifyCredentials("username", "password");

            assertEquals(user, result);
        }

        @Test
        @DisplayName("Given invalid credentials should return null")
        void givenInvalidCredentials_ShouldReturnNull() {
            when(userDao.verifyCredentials("username", "wrongpassword")).thenReturn(null);

            User result = userRepository.verifyCredentials("username", "wrongpassword");

            assertNull(result);
        }
    }
}
