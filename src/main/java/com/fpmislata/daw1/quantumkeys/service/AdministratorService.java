package com.fpmislata.daw1.quantumkeys.service;

import com.fpmislata.daw1.quantumkeys.entity.Administrator;

public interface AdministratorService {
    Administrator findById (int id);
    Administrator findAll (int id);
}
