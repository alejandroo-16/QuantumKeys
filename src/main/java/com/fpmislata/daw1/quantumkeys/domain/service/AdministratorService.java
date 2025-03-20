package com.fpmislata.daw1.quantumkeys.domain.service;

import com.fpmislata.daw1.quantumkeys.domain.entity.Administrator;

public interface AdministratorService {
    Administrator findById (int id);
    Administrator findAll (int id);
}
