package com.fpmislata.daw1.quantumkeys.service;

import com.fpmislata.daw1.quantumkeys.entity.User;

import java.time.LocalDate;

public interface UserService {
    User findById (int id);
    User findByEmail(String email);
    User findByUsername(String username);

}
