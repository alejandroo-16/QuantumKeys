package com.fpmislata.daw1.quantumkeys.unit.persistance.repository.impl;


import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.persistance.dao.UserDao;
import com.fpmislata.daw1.quantumkeys.persistance.repository.UserRepository;
import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.UserRepositoryImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserRepositoryImplTest {

    @Mock
    private UserDao userDao;

    @InjectMocks
    private UserRepositoryImpl userRepository;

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
        void givenNonExistingId_ShouldReturnNull() {
            when(userDao.findById(1000)).thenReturn(null);
            User user = userRepository.findById(1000);

            assertNull(user);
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
            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non correct email should return not found")
        void givenNonExistingEmail_ShouldReturnNull() {
            when(userDao.findByEmail("holasdjad")).thenReturn(null);
            User user = userRepository.findByEmail("holasdjad");

            assertNull(user);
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

            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given a non correct username should return null")
        void givenNonExistingUsername_ShouldReturnNull() {
            when(userDao.findByUsername("45b")).thenReturn(null);
            User user = userRepository.findByUsername("45b");

            assertNull(user);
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

            assertEquals(user, userResult);
        }

        @Test
        @DisplayName("Given null user data, should not create user")
        void givenNonCorrectDataUser_ShouldNotCreateUser() {
            User user = null;
            ;
            when(userDao.createUser(user)).thenReturn(null);
            userRepository.createUser(user);

            assertNull(user);
        }
    }

    @Test
    @DisplayName("Given a correct data user should delete user")
    void givenCorrectDataUser_ShouldDeleteUser() {
        userRepository.deleteUser(1);
        verify(userDao).deleteUser(1);
    }
}