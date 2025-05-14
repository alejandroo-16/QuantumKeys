package com.fpmislata.daw1.quantumkeys.domain.service.impl;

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
        User user = userRepository.findById(id);
        if (user != null) {
            return user;
        }
        return null;
    }

    @Override
    public User findByEmail(String email) {
        User user = userRepository.findByEmail(email);
        if (user != null) {
            return userRepository.findByEmail(email);
        }
        return null;
    }

    @Override
    public User findByUsername(String username) {
        User user = userRepository.findByUsername(username);
        if (user != null) {
            return userRepository.findByUsername(username);
        }
        return null;
    }

    @Override
    public User createUser(User user) {
        if (user != null) {
            return userRepository.createUser(user);
        }
        return null;
    }

    @Override
    public void deleteUser(int id) {
        User user = userRepository.findById(id);
        if (user != null) {
            userRepository.deleteUser(id);
        }
    }
}