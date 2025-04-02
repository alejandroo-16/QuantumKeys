package com.fpmislata.daw1.quantumkeys.domain.service;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;

public interface UserService {
    User findById (int id);
    User findByEmail(String email);
    User findByUsername(String username);
    User createUser(User user);
    void deleteUser(int id);
}
