package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import com.fpmislata.daw1.quantumkeys.common.utils.PasswordUtil;
import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.domain.service.UserService;
import com.fpmislata.daw1.quantumkeys.persistance.repository.UserRepository;

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User findById(int id) {
        return userRepository.findById(id);
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User createUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }

        if (!verifyPasswords(user.getUser_password(), user.getConfirm_password())) {
            throw new IllegalArgumentException("Las contraseñas no coinciden");
        }

        String hashedPassword = PasswordUtil.hashPassword(user.getUser_password());
        user.setUser_password(hashedPassword);

        return userRepository.createUser(user);
    }

    @Override
    public boolean deleteUser(int id) {
        User user = userRepository.findById(id);
        if (user != null) {
            return userRepository.deleteUser(id);
        }
        return false; 
    }

    @Override
    public User verifyCredentials(String username, String user_password) {
        return userRepository.verifyCredentials(username, user_password);
    }

    @Override
    public boolean verifyPasswords(String user_password, String confirm_password) {
        return user_password != null && user_password.equals(confirm_password);
    }

    @Override
    public void updateUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        userRepository.updateUser(user);
    }
}
