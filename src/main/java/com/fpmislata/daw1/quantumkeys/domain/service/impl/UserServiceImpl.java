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
        if(user == null){
            throw new RuntimeException("User not found");
        }
        return user;
    }

    @Override
    public User findByEmail(String email) {
        User user = userRepository.findByEmail(email);
        if(user == null){
            throw new RuntimeException("User not found");
        }
        return userRepository.findByEmail(email);
    }

    @Override
    public User findByUsername(String username) {
        User user = userRepository.findByUsername(username);
        if(user == null){
            throw new RuntimeException("User not found");
        }
        return userRepository.findByUsername(username);
    }

    @Override
    public User createUser(User user) {
        if(user == null){
            throw new RuntimeException("User must not be null");
        }
        return userRepository.createUser(user);
    }

    @Override
    public void deleteUser(int id) {
        User user = userRepository.findById(id);
        if(user == null){
            throw new RuntimeException("User not found");
        }
        userRepository.deleteUser(id);
    }
}