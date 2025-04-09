package com.fpmislata.daw1.quantumkeys.unit.persistance.repository.impl;


import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.UserDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserRepositoryImplTest {

    @Mock
    private UserDao userDao;

    @InjectMocks
    private UserRepository userRepository;

    @Nested
    class findById {
        @Test
        @DisplayName("Given a correct ID should return user")
        void givenExistingId_ShouldReturnUser() {
            User user = new User();
            when(userDao.findById(1)).thenReturn(user);
            User userResult = userRepository.findById(1);
            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non correct ID should return null ")
        void givenNonExistingId_ShouldThrowException() {
            when(userDao.findById(1000)).thenReturn(null);
            RuntimeException exception = assertThrows(RuntimeException.class, () -> {
                userRepository.findById(1000);
            });
            assertEquals("User not found", exception.getMessage());
        }
    }

    @Nested
    class findByEmail {
        @Test
        @DisplayName("Given a correct email should return user")
        void givenExistingEmail_ShouldReturnUser() {
            User user = new User();
            when(userDao.findByEmail("holasdjad@gjs.com")).thenReturn(user);
            User userResult = userRepository.findByEmail("holasdjad@gjs.com");
            assertEquals(user,userResult);
        }

        @Test
        @DisplayName("Given a non correct email should return not found")
        void givenNonExistingId_ShouldThrowException() {
            when(userDao.findByEmail("holasdjad")).thenReturn(null);
            RuntimeException exception = assertThrows(RuntimeException.class, () -> {
                userRepository.findByEmail("holasdjad");
            });
            assertEquals("User not found",exception.getMessage());
        }
    }

    @Nested
    class findByUsername {
        @Test
        @DisplayName("Given a correct username should return user")
        void givenExistingUsername_ShouldReturnUser() {
            User user = new User();
            when(userDao.findByUsername("pepe45")).thenReturn(user);
            User userResult = userRepository.findByUsername("pepe45");
            assertEquals(user,userResult);
        }

        @Test
        @DisplayName("Given a non correct username should return null")
        void givenNonExistingUsername_ShouldNotReturnNull() {
            when(userDao.findByUsername("45b")).thenReturn(null);
            RuntimeException exception = assertThrows(RuntimeException.class, () -> {
                userRepository.findByUsername("45b");
            });
            assertEquals("User not found",exception.getMessage());
        }
    }

    @Nested
    class createUser {
        @Test
        @DisplayName("Given a correct data user should create user")
        void givenCorrectDataUser_ShouldCreateUser() {
            User user = new User();
            when(userDao.createUser(user)).thenReturn(user);
            User userResult = userRepository.createUser(user);
            assertEquals(user,userResult);
        }

        @Test
        @DisplayName("Given null user data, should not create user")
        void givenNonCorrectDataUser_ShouldNotCreateUser() {
            RuntimeException exception = assertThrows(RuntimeException.class, () -> {
                userRepository.createUser(null);
            });
            assertEquals("User must not be null", exception.getMessage());
        }
    }

    @Nested
    class deleteUser {
        @Test
        @DisplayName("Given a correct data user should delete user")
        void givenCorrectDataUser_ShouldDeleteUser() {
            User user = new User();
            when(userDao.findById(1)).thenReturn(user);
            userRepository.deleteUser(1);
        }

        @Test
        @DisplayName("Given a non correct data user should not delete user")
        void givenNonCorrectDataUser_ShouldNotDeleteUser() {
            when(userDao.findById(1000)).thenReturn(null);
            RuntimeException exception = assertThrows(RuntimeException.class, () -> {
                userRepository.deleteUser(1000);
            });
            assertEquals("User not found", exception.getMessage());
        }
    }
}