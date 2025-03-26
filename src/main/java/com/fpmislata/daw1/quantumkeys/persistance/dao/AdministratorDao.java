package com.fpmislata.daw1.quantumkeys.persistance.dao;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Administrator;

public interface AdministratorDao {
    Administrator findAdminById(int id);
    List<Administrator> findAllAdmins();
}
