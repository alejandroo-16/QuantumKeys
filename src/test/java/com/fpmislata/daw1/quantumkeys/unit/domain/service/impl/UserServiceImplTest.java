package com.fpmislata.daw1.quantumkeys.unit.domain.service.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.UserServiceImpl;
import com.fpmislata.daw1.quantumkeys.persistance.repository.UserRepository;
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
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Nested
    class findById {
        @Test
        @DisplayName("Given a correct ID should return user")
        void givenExistingId_ShouldReturnUser() {
            User user = new User();
            when(userRepository.findById(1)).thenReturn(user);
            User userResult = userService.findById(1);
            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non correct ID should return null")
        void givenNonExistingId_ShouldReturnNull() {
            when(userRepository.findById(1000)).thenReturn(null);
            User result = userService.findById(1000);
            assertNull(result, "User not found");
        }
    }

    @Nested
    class findByEmail {
        @Test
        @DisplayName("Given a correct email should return user")
        void givenExistingEmail_ShouldReturnUser() {
            User user = new User();
            when(userRepository.findByEmail("holasdjad@gjs.com")).thenReturn(user);
            User userResult = userService.findByEmail("holasdjad@gjs.com");
            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non correct email should return null")
        void givenNonExistingEmail_ShouldReturnNull() {
            when(userRepository.findByEmail("holasdjad")).thenReturn(null);
            User result = userService.findByEmail("holasdjad");
            assertNull(result, "Email not found");
        }
    }

    @Nested
    class findByUsername {
        @Test
        @DisplayName("Given a correct username should return user")
        void givenExistingUsername_ShouldReturnUser() {
            User user = new User();
            when(userRepository.findByUsername("pepe45")).thenReturn(user);
            User userResult = userService.findByUsername("pepe45");
            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non correct username should return null")
        void givenNonExistingUsername_ShouldReturnNull() {
            when(userRepository.findByUsername("45b")).thenReturn(null);
            User result = userService.findByUsername("45b");
            assertNull(result, "Username not found");
        }
    }

    @Nested
    class createUser {
        @Test
        @DisplayName("Given correct user data should create user")
        void givenCorrectDataUser_ShouldCreateUser() {
            User user = new User();
            user.setUser_password("validPassword");
            user.setConfirm_password("validPassword");
            when(userRepository.createUser(user)).thenReturn(user);
            User userResult = userService.createUser(user);
            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given null user data, should throw exception")
        void givenNullUserData_ShouldThrowException() {
            assertThrows(IllegalArgumentException.class, () -> userService.createUser(null));
        }

        @Test
        @DisplayName("Given mismatched passwords, should throw exception")
        void givenMismatchedPasswords_ShouldThrowException() {
            User user = new User();
            user.setUser_password("validPassword");
            user.setConfirm_password("invalidPassword");
            assertThrows(IllegalArgumentException.class, () -> userService.createUser(user));
        }
    }

    @Nested
    class deleteUser {

        @Test
        @DisplayName("Given a correct data user should delete user")
        void givenCorrectDataUser_ShouldDeleteUser() {
            User user = new User();
            when(userRepository.findById(1)).thenReturn(user);

            userService.deleteUser(1);

            verify(userRepository, times(1)).deleteUser(1);
        }

        @Test
        @DisplayName("Given a non-existing user should not delete user")
        void givenNonExistingUser_ShouldNotDeleteUser() {
            when(userRepository.findById(1000)).thenReturn(null);

            userService.deleteUser(1000);

            verify(userRepository, never()).deleteUser(1000);
        }
    }

    @Nested
    class verifyCredentials {

        @Test
        @DisplayName("Given valid credentials should return user")
        void givenValidCredentials_ShouldReturnUser() {
            User user = new User();
            when(userRepository.verifyCredentials("usuario", "contraseña")).thenReturn(user);

            User result = userService.verifyCredentials("usuario", "contraseña");

            assertNotNull(result);
            assertEquals(user, result);
        }

        @Test
        @DisplayName("Given invalid credentials should return null")
        void givenInvalidCredentials_ShouldReturnNull() {
            when(userRepository.verifyCredentials("usuario", "wrongpass")).thenReturn(null);

            User result = userService.verifyCredentials("usuario", "wrongpass");

            assertNull(result);
        }
    }

    @Nested
    class updateUser {

        @Test
        @DisplayName("Given valid user should call repository update")
        void givenValidUser_ShouldCallRepositoryUpdate() {
            User user = new User();
            user.setId(1);
            user.setUsername("usuario");
            user.setEmail("email@ejemplo.com");
            user.setUser_password("hashedPassword");

            userService.updateUser(user);

            verify(userRepository, times(1)).updateUser(user);
        }

        @Test
        @DisplayName("Given null user should throw IllegalArgumentException")
        void givenNullUser_ShouldThrowIllegalArgumentException() {
            assertThrows(IllegalArgumentException.class, () -> userService.updateUser(null));
        }
    }

}
