package com.fpmislata.daw1.quantumkeys.persistance.repository;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Administrator;

public interface AdministratorRepository {
    Administrator findAdminById(int id);
    List<Administrator> findAllAdmins();

}
