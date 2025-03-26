package com.fpmislata.daw1.quantumkeys.domain.service;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Administrator;

public interface AdministratorService {
    Administrator findAdminById (int id);
    List<Administrator> findAllAdmins();
}
