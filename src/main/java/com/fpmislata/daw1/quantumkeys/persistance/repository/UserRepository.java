package com.fpmislata.daw1.quantumkeys.persistance.repository;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;

public interface UserRepository {
    User findById(int id);
    User findByUsername(String username);
    User findByEmail(String email);
    User createUser(User user);
    boolean deleteUser(int id);
    User verifyCredentials(String username,String user_password);
    void updateUser(User user);
}
