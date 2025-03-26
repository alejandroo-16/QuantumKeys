package com.fpmislata.daw1.quantumkeys.persistance.repository.impl;

import java.util.List;

import com.fpmislata.daw1.quantumkeys.domain.entity.Administrator;
import com.fpmislata.daw1.quantumkeys.persistance.repository.AdministratorRepository;
import com.fpmislata.daw1.quantumkeys.persistance.dao.AdministratorDao;
import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.AdministratorDaoImpl;



public class AdministratorRepositoryImpl implements AdministratorRepository {
    private final AdministratorDao administratorDao;

    public AdministratorRepositoryImpl(){
        this.administratorDao=new AdministratorDaoImpl();
    }

    @Override
    public Administrator findAdminById(int id) {
        return administratorDao.findAdminById(id);
    }

    @Override
    public List<Administrator> findAllAdmins() {
        return administratorDao.findAllAdmins();
    }

    
}
