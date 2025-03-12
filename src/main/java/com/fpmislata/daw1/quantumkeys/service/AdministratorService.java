package com.fpmislata.daw1.quantumkeys.service;

import com.fpmislata.daw1.quantumkeys.entity.Administrator;
import com.fpmislata.daw1.quantumkeys.entity.User;

import java.time.LocalDate;

public interface AdministratorService {
    Administrator findById (int id);
    Administrator findAll (int id);
}
