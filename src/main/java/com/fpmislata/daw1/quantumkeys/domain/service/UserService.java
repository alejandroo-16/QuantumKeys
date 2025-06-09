package com.fpmislata.daw1.quantumkeys.domain.service;

import com.fpmislata.daw1.quantumkeys.domain.entity.User;

public interface UserService {
    User findById (int id);
    User findByEmail(String email);
    User findByUsername(String username);
    User createUser(User user);
    boolean deleteUser(int id);
    User verifyCredentials(String username,String user_password);
    boolean verifyPasswords(String user_password,String confirm_password);
    void updateUser(User user);
}
